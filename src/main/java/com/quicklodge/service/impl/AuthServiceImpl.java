package com.quicklodge.service.impl;

import com.quicklodge.config.JwtTokenProvider;
import com.quicklodge.dto.LoginDTO;
import com.quicklodge.dto.RegisterDTO;
import com.quicklodge.dto.TokenDTO;
import com.quicklodge.entity.Role;
import com.quicklodge.entity.User;
import com.quicklodge.entity.enums.RoleEnum;
import com.quicklodge.entity.enums.StatutUtilisateur;
import com.quicklodge.exception.BusinessException;
import com.quicklodge.exception.ResourceNotFoundException;
import com.quicklodge.repository.RoleRepository;
import com.quicklodge.repository.UserRepository;
import com.quicklodge.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.stream.Collectors;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtTokenProvider tokenProvider;
    
    @Override
    public TokenDTO login(LoginDTO loginDTO) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                loginDTO.getUsernameOrEmail(),
                loginDTO.getPassword()
            )
        );
        
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String token = tokenProvider.generateToken(authentication);
        
        User user = userRepository.findByUsernameOrEmail(
            loginDTO.getUsernameOrEmail(), 
            loginDTO.getUsernameOrEmail()
        ).orElseThrow(() -> new ResourceNotFoundException("User", "usernameOrEmail", loginDTO.getUsernameOrEmail()));
        
        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);
        
        return new TokenDTO(token, "Bearer");
    }
    
    @Override
    public TokenDTO register(RegisterDTO registerDTO) {
        if (userRepository.existsByUsername(registerDTO.getUsername())) {
            throw new BusinessException("Username is already taken!");
        }
        
        if (userRepository.existsByEmail(registerDTO.getEmail())) {
            throw new BusinessException("Email is already in use!");
        }
        
        User user = new User();
        user.setUsername(registerDTO.getUsername());
        user.setEmail(registerDTO.getEmail());
        user.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
        user.setFirstName(registerDTO.getFirstName());
        user.setLastName(registerDTO.getLastName());
        user.setPhone(registerDTO.getPhone());
        user.setStatut(StatutUtilisateur.ACTIF);
        user.setEmailVerified(false);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        
        Set<Role> roles = new HashSet<>();
        Role userRole = roleRepository.findByName(RoleEnum.ROLE_USER)
            .orElseThrow(() -> new ResourceNotFoundException("Role", "name", RoleEnum.ROLE_USER));
        roles.add(userRole);
        user.setRoles(roles);
        
        user = userRepository.save(user);
        
        // Créer une authentification pour générer le token
        org.springframework.security.core.userdetails.UserDetails userDetails = 
            org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .authorities(user.getRoles().stream()
                    .map(role -> new org.springframework.security.core.authority.SimpleGrantedAuthority(role.getName().name()))
                    .collect(java.util.stream.Collectors.toList()))
                .build();
        
        Authentication authentication = new UsernamePasswordAuthenticationToken(
            userDetails, null, userDetails.getAuthorities());
        
        String token = tokenProvider.generateToken(authentication);
        
        return new TokenDTO(token, "Bearer");
    }
}

package com.quicklodge.service.impl;

import com.quicklodge.dto.ChangePasswordDTO;
import com.quicklodge.dto.UserDTO;
import com.quicklodge.entity.User;
import com.quicklodge.exception.ResourceNotFoundException;
import com.quicklodge.exception.UnauthorizedException;
import com.quicklodge.mapper.UserMapper;
import com.quicklodge.repository.UserRepository;
import com.quicklodge.security.SecurityService;
import com.quicklodge.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private SecurityService securityService;
    
    @Override
    public UserDTO getCurrentUser() {
        User user = securityService.getCurrentUser();
        return userMapper.toDTO(user);
    }
    
    @Override
    public UserDTO getUserById(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        return userMapper.toDTO(user);
    }
    
    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
            .map(userMapper::toDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public UserDTO updateUser(UserDTO userDTO) {
        User currentUser = securityService.getCurrentUser();
        User user = userRepository.findById(currentUser.getId())
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", currentUser.getId()));
        
        if (userDTO.getFirstName() != null) user.setFirstName(userDTO.getFirstName());
        if (userDTO.getLastName() != null) user.setLastName(userDTO.getLastName());
        if (userDTO.getPhone() != null) user.setPhone(userDTO.getPhone());
        if (userDTO.getAvatarUrl() != null) user.setAvatarUrl(userDTO.getAvatarUrl());
        
        user = userRepository.save(user);
        return userMapper.toDTO(user);
    }
    
    @Override
    public void changePassword(ChangePasswordDTO changePasswordDTO) {
        User user = securityService.getCurrentUser();
        
        if (!passwordEncoder.matches(changePasswordDTO.getCurrentPassword(), user.getPassword())) {
            throw new UnauthorizedException("Current password is incorrect");
        }
        
        user.setPassword(passwordEncoder.encode(changePasswordDTO.getNewPassword()));
        userRepository.save(user);
    }
    
    @Override
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        userRepository.delete(user);
    }
}

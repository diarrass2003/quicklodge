package com.quicklodge.service.impl;

import com.quicklodge.dto.VoyageurDTO;
import com.quicklodge.entity.User;
import com.quicklodge.entity.Voyageur;
import com.quicklodge.exception.ResourceNotFoundException;
import com.quicklodge.mapper.UserMapper;
import com.quicklodge.repository.UserRepository;
import com.quicklodge.repository.VoyageurRepository;
import com.quicklodge.security.SecurityService;
import com.quicklodge.service.VoyageurService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class VoyageurServiceImpl implements VoyageurService {
    
    @Autowired
    private VoyageurRepository voyageurRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ModelMapper modelMapper;
    
    @Autowired
    private SecurityService securityService;
    
    @Override
    public VoyageurDTO getVoyageurById(Long id) {
        Voyageur voyageur = voyageurRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Voyageur", "id", id));
        return toDTO(voyageur);
    }
    
    @Override
    public VoyageurDTO getVoyageurByUserId(Long userId) {
        Voyageur voyageur = voyageurRepository.findByUserId(userId)
            .orElseThrow(() -> new ResourceNotFoundException("Voyageur", "userId", userId));
        return toDTO(voyageur);
    }
    
    @Override
    public VoyageurDTO createVoyageur(VoyageurDTO voyageurDTO) {
        User user = userRepository.findById(voyageurDTO.getUserId())
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", voyageurDTO.getUserId()));
        
        Voyageur voyageur = modelMapper.map(voyageurDTO, Voyageur.class);
        voyageur.setUser(user);
        voyageur = voyageurRepository.save(voyageur);
        return toDTO(voyageur);
    }
    
    @Override
    public VoyageurDTO updateVoyageur(Long id, VoyageurDTO voyageurDTO) {
        Voyageur voyageur = voyageurRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Voyageur", "id", id));
        
        modelMapper.map(voyageurDTO, voyageur);
        voyageur = voyageurRepository.save(voyageur);
        return toDTO(voyageur);
    }
    
    @Override
    public List<VoyageurDTO> getAllVoyageurs() {
        return voyageurRepository.findAll().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public void deleteVoyageur(Long id) {
        Voyageur voyageur = voyageurRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Voyageur", "id", id));
        voyageurRepository.delete(voyageur);
    }
    
    private VoyageurDTO toDTO(Voyageur voyageur) {
        VoyageurDTO dto = modelMapper.map(voyageur, VoyageurDTO.class);
        if (voyageur.getUser() != null) {
            dto.setUserId(voyageur.getUser().getId());
        }
        return dto;
    }
}

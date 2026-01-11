package com.quicklodge.service.impl;

import com.quicklodge.dto.ChambreDTO;
import com.quicklodge.entity.Chambre;
import com.quicklodge.entity.Etablissement;
import com.quicklodge.exception.ResourceNotFoundException;
import com.quicklodge.repository.ChambreRepository;
import com.quicklodge.repository.EtablissementRepository;
import com.quicklodge.service.ChambreService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ChambreServiceImpl implements ChambreService {
    
    @Autowired
    private ChambreRepository chambreRepository;
    
    @Autowired
    private EtablissementRepository etablissementRepository;
    
    @Autowired
    private ModelMapper modelMapper;
    
    @Override
    public ChambreDTO createChambre(ChambreDTO chambreDTO) {
        Etablissement etablissement = etablissementRepository.findById(chambreDTO.getEtablissementId())
            .orElseThrow(() -> new ResourceNotFoundException("Etablissement", "id", chambreDTO.getEtablissementId()));
        
        Chambre chambre = modelMapper.map(chambreDTO, Chambre.class);
        chambre.setEtablissement(etablissement);
        chambre = chambreRepository.save(chambre);
        return toDTO(chambre);
    }
    
    @Override
    public ChambreDTO getChambreById(Long id) {
        Chambre chambre = chambreRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Chambre", "id", id));
        return toDTO(chambre);
    }
    
    @Override
    public List<ChambreDTO> getChambresByEtablissement(Long etablissementId) {
        return chambreRepository.findByEtablissementId(etablissementId).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public ChambreDTO updateChambre(Long id, ChambreDTO chambreDTO) {
        Chambre chambre = chambreRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Chambre", "id", id));
        
        modelMapper.map(chambreDTO, chambre);
        chambre = chambreRepository.save(chambre);
        return toDTO(chambre);
    }
    
    @Override
    public void deleteChambre(Long id) {
        Chambre chambre = chambreRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Chambre", "id", id));
        chambreRepository.delete(chambre);
    }
    
    private ChambreDTO toDTO(Chambre chambre) {
        ChambreDTO dto = modelMapper.map(chambre, ChambreDTO.class);
        if (chambre.getEtablissement() != null) {
            dto.setEtablissementId(chambre.getEtablissement().getId());
        }
        if (chambre.getTypeChambre() != null) {
            dto.setTypeChambreId(chambre.getTypeChambre().getId());
        }
        return dto;
    }
}

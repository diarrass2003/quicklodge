package com.quicklodge.service.impl;

import com.quicklodge.dto.EtablissementDTO;
import com.quicklodge.dto.EtablissementSearchDTO;
import com.quicklodge.dto.request.CreateEtablissementRequest;
import com.quicklodge.entity.Etablissement;
import com.quicklodge.entity.User;
import com.quicklodge.entity.enums.StatutEtablissement;
import com.quicklodge.exception.ResourceNotFoundException;
import com.quicklodge.mapper.EtablissementMapper;
import com.quicklodge.repository.EtablissementRepository;
import com.quicklodge.security.SecurityService;
import com.quicklodge.service.EtablissementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class EtablissementServiceImpl implements EtablissementService {
    
    @Autowired
    private EtablissementRepository etablissementRepository;
    
    @Autowired
    private EtablissementMapper etablissementMapper;
    
    @Autowired
    private SecurityService securityService;
    
    @Override
    public EtablissementDTO createEtablissement(CreateEtablissementRequest request) {
        User proprietaire = securityService.getCurrentUser();
        
        Etablissement etablissement = new Etablissement();
        etablissement.setNom(request.getNom());
        etablissement.setDescription(request.getDescription());
        etablissement.setAdresse(request.getAdresse());
        etablissement.setVille(request.getVille());
        etablissement.setCodePostal(request.getCodePostal());
        etablissement.setPays(request.getPays());
        etablissement.setLatitude(request.getLatitude());
        etablissement.setLongitude(request.getLongitude());
        etablissement.setNumeroTelephone(request.getNumeroTelephone());
        etablissement.setEmail(request.getEmail());
        etablissement.setSiteWeb(request.getSiteWeb());
        etablissement.setNombreEtoiles(request.getNombreEtoiles());
        etablissement.setProprietaire(proprietaire);
        etablissement.setStatut(StatutEtablissement.EN_ATTENTE);
        etablissement.setNombreAvis(0);
        etablissement.setCreatedAt(LocalDateTime.now());
        etablissement.setUpdatedAt(LocalDateTime.now());
        if (request.getImages() != null) {
            etablissement.setImages(request.getImages());
        }
        etablissement.setImagePrincipaleUrl(request.getImagePrincipaleUrl());
        
        etablissement = etablissementRepository.save(etablissement);
        return etablissementMapper.toDTO(etablissement);
    }
    
    @Override
    public EtablissementDTO getEtablissementById(Long id) {
        Etablissement etablissement = etablissementRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Etablissement", "id", id));
        return etablissementMapper.toDTO(etablissement);
    }
    
    @Override
    public List<EtablissementDTO> getAllEtablissements() {
        return etablissementRepository.findAll().stream()
            .map(etablissementMapper::toDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<EtablissementDTO> searchEtablissements(EtablissementSearchDTO searchDTO) {
        List<Etablissement> etablissements = etablissementRepository.searchEtablissements(
            searchDTO.getVille(),
            searchDTO.getPays(),
            null, null, null, null,
            searchDTO.getNombreEtoiles(),
            searchDTO.getPrixMin(),
            searchDTO.getPrixMax()
        );
        return etablissements.stream()
            .map(etablissementMapper::toDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public EtablissementDTO updateEtablissement(Long id, EtablissementDTO etablissementDTO) {
        Etablissement etablissement = etablissementRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Etablissement", "id", id));
        
        Etablissement updated = etablissementMapper.toEntity(etablissementDTO);
        updated.setId(etablissement.getId());
        updated.setProprietaire(etablissement.getProprietaire());
        updated.setUpdatedAt(LocalDateTime.now());
        
        etablissement = etablissementRepository.save(updated);
        return etablissementMapper.toDTO(etablissement);
    }
    
    @Override
    public void deleteEtablissement(Long id) {
        Etablissement etablissement = etablissementRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Etablissement", "id", id));
        etablissementRepository.delete(etablissement);
    }
}

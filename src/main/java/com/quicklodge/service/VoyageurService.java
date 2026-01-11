package com.quicklodge.service;

import com.quicklodge.dto.VoyageurDTO;

import java.util.List;

public interface VoyageurService {
    
    VoyageurDTO getVoyageurById(Long id);
    
    VoyageurDTO getVoyageurByUserId(Long userId);
    
    VoyageurDTO createVoyageur(VoyageurDTO voyageurDTO);
    
    VoyageurDTO updateVoyageur(Long id, VoyageurDTO voyageurDTO);
    
    List<VoyageurDTO> getAllVoyageurs();
    
    void deleteVoyageur(Long id);
}

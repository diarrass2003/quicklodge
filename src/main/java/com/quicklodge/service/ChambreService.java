package com.quicklodge.service;

import com.quicklodge.dto.ChambreDTO;

import java.util.List;

public interface ChambreService {
    
    ChambreDTO createChambre(ChambreDTO chambreDTO);
    
    ChambreDTO getChambreById(Long id);
    
    List<ChambreDTO> getChambresByEtablissement(Long etablissementId);
    
    ChambreDTO updateChambre(Long id, ChambreDTO chambreDTO);
    
    void deleteChambre(Long id);
}

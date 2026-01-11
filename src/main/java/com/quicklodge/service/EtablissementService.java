package com.quicklodge.service;

import com.quicklodge.dto.EtablissementDTO;
import com.quicklodge.dto.EtablissementSearchDTO;
import com.quicklodge.dto.request.CreateEtablissementRequest;

import java.util.List;

public interface EtablissementService {
    
    EtablissementDTO createEtablissement(CreateEtablissementRequest request);
    
    EtablissementDTO getEtablissementById(Long id);
    
    List<EtablissementDTO> getAllEtablissements();
    
    List<EtablissementDTO> searchEtablissements(EtablissementSearchDTO searchDTO);
    
    EtablissementDTO updateEtablissement(Long id, EtablissementDTO etablissementDTO);
    
    void deleteEtablissement(Long id);
}

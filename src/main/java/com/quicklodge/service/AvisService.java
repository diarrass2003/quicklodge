package com.quicklodge.service;

import com.quicklodge.dto.AvisDTO;
import com.quicklodge.dto.request.CreateAvisRequest;

import java.util.List;

public interface AvisService {
    
    AvisDTO createAvis(CreateAvisRequest request);
    
    AvisDTO getAvisById(Long id);
    
    List<AvisDTO> getAvisByEtablissement(Long etablissementId);
    
    AvisDTO updateAvis(Long id, AvisDTO avisDTO);
    
    void deleteAvis(Long id);
    
    void approveAvis(Long id);
    
    void rejectAvis(Long id);
}

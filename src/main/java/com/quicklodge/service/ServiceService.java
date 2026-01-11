package com.quicklodge.service;

import com.quicklodge.dto.ServiceDTO;

import java.util.List;

public interface ServiceService {
    
    ServiceDTO createService(ServiceDTO serviceDTO);
    
    ServiceDTO getServiceById(Long id);
    
    List<ServiceDTO> getServicesByEtablissement(Long etablissementId);
    
    ServiceDTO updateService(Long id, ServiceDTO serviceDTO);
    
    void deleteService(Long id);
}

package com.quicklodge.service.impl;

import com.quicklodge.dto.ServiceDTO;
import com.quicklodge.entity.Service;
import com.quicklodge.exception.ResourceNotFoundException;
import com.quicklodge.mapper.ServiceMapper;
import com.quicklodge.repository.ServiceRepository;
import com.quicklodge.service.ServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ServiceServiceImpl implements ServiceService {
    
    @Autowired
    private ServiceRepository serviceRepository;
    
    @Autowired
    private ServiceMapper serviceMapper;
    
    @Override
    public ServiceDTO createService(ServiceDTO serviceDTO) {
        Service service = serviceMapper.toEntity(serviceDTO);
        service = serviceRepository.save(service);
        return serviceMapper.toDTO(service);
    }
    
    @Override
    public ServiceDTO getServiceById(Long id) {
        Service service = serviceRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Service", "id", id));
        return serviceMapper.toDTO(service);
    }
    
    @Override
    public List<ServiceDTO> getServicesByEtablissement(Long etablissementId) {
        return serviceRepository.findByEtablissementId(etablissementId).stream()
            .map(serviceMapper::toDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public ServiceDTO updateService(Long id, ServiceDTO serviceDTO) {
        Service service = serviceRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Service", "id", id));
        Service updated = serviceMapper.toEntity(serviceDTO);
        updated.setId(service.getId());
        service = serviceRepository.save(updated);
        return serviceMapper.toDTO(service);
    }
    
    @Override
    public void deleteService(Long id) {
        Service service = serviceRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Service", "id", id));
        serviceRepository.delete(service);
    }
}

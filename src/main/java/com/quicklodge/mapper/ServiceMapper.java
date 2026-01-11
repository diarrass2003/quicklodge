package com.quicklodge.mapper;

import com.quicklodge.dto.ServiceDTO;
import com.quicklodge.entity.Service;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ServiceMapper {
    
    @Autowired
    private ModelMapper modelMapper;
    
    public ServiceDTO toDTO(Service service) {
        ServiceDTO dto = modelMapper.map(service, ServiceDTO.class);
        if (service.getEtablissement() != null) {
            dto.setEtablissementId(service.getEtablissement().getId());
        }
        if (service.getCategorie() != null) {
            dto.setCategorieId(service.getCategorie().getId());
        }
        return dto;
    }
    
    public Service toEntity(ServiceDTO dto) {
        return modelMapper.map(dto, Service.class);
    }
}

package com.quicklodge.mapper;

import com.quicklodge.dto.AvisDTO;
import com.quicklodge.entity.Avis;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AvisMapper {
    
    @Autowired
    private ModelMapper modelMapper;
    
    public AvisDTO toDTO(Avis avis) {
        AvisDTO dto = modelMapper.map(avis, AvisDTO.class);
        if (avis.getReservation() != null) {
            dto.setReservationId(avis.getReservation().getId());
        }
        if (avis.getEtablissement() != null) {
            dto.setEtablissementId(avis.getEtablissement().getId());
        }
        if (avis.getVoyageur() != null) {
            dto.setVoyageurId(avis.getVoyageur().getId());
        }
        return dto;
    }
    
    public Avis toEntity(AvisDTO dto) {
        return modelMapper.map(dto, Avis.class);
    }
}

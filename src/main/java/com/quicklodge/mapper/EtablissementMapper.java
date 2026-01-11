package com.quicklodge.mapper;

import com.quicklodge.dto.EtablissementDTO;
import com.quicklodge.entity.Etablissement;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class EtablissementMapper {
    
    @Autowired
    private ModelMapper modelMapper;
    
    public EtablissementDTO toDTO(Etablissement etablissement) {
        EtablissementDTO dto = modelMapper.map(etablissement, EtablissementDTO.class);
        if (etablissement.getProprietaire() != null) {
            dto.setProprietaireId(etablissement.getProprietaire().getId());
        }
        return dto;
    }
    
    public Etablissement toEntity(EtablissementDTO dto) {
        return modelMapper.map(dto, Etablissement.class);
    }
}

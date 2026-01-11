package com.quicklodge.mapper;

import com.quicklodge.dto.ReservationDTO;
import com.quicklodge.entity.Reservation;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ReservationMapper {
    
    @Autowired
    private ModelMapper modelMapper;
    
    public ReservationDTO toDTO(Reservation reservation) {
        ReservationDTO dto = modelMapper.map(reservation, ReservationDTO.class);
        if (reservation.getVoyageur() != null) {
            dto.setVoyageurId(reservation.getVoyageur().getId());
        }
        if (reservation.getChambre() != null) {
            dto.setChambreId(reservation.getChambre().getId());
        }
        return dto;
    }
    
    public Reservation toEntity(ReservationDTO dto) {
        return modelMapper.map(dto, Reservation.class);
    }
}

package com.quicklodge.service.impl;

import com.quicklodge.dto.StatistiqueDTO;
import com.quicklodge.repository.EtablissementRepository;
import com.quicklodge.repository.ReservationRepository;
import com.quicklodge.repository.VoyageurRepository;
import com.quicklodge.service.StatistiqueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
@Transactional
public class StatistiqueServiceImpl implements StatistiqueService {
    
    @Autowired
    private ReservationRepository reservationRepository;
    
    @Autowired
    private EtablissementRepository etablissementRepository;
    
    @Autowired
    private VoyageurRepository voyageurRepository;
    
    @Override
    public StatistiqueDTO getGlobalStatistics() {
        StatistiqueDTO stats = new StatistiqueDTO();
        stats.setTotalReservations((long) reservationRepository.findAll().size());
        stats.setTotalEtablissements((long) etablissementRepository.findAll().size());
        stats.setTotalVoyageurs((long) voyageurRepository.findAll().size());
        stats.setRevenusTotaux(BigDecimal.ZERO);
        stats.setReservationsParMois(new HashMap<>());
        stats.setRevenusParMois(new HashMap<>());
        return stats;
    }
    
    @Override
    public StatistiqueDTO getStatisticsByEtablissement(Long etablissementId) {
        StatistiqueDTO stats = new StatistiqueDTO();
        long count = reservationRepository.findByChambreEtablissementId(etablissementId).size();
        stats.setTotalReservations(count);
        stats.setRevenusTotaux(BigDecimal.ZERO);
        stats.setReservationsParMois(new HashMap<>());
        stats.setRevenusParMois(new HashMap<>());
        return stats;
    }
}

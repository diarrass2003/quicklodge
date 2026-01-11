package com.quicklodge.service;

import com.quicklodge.dto.StatistiqueDTO;

public interface StatistiqueService {
    
    StatistiqueDTO getGlobalStatistics();
    
    StatistiqueDTO getStatisticsByEtablissement(Long etablissementId);
}

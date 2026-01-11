package com.quicklodge.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

public class PriceCalculator {
    
    public static BigDecimal calculateReservationPrice(BigDecimal prixNuit, int nombreNuits) {
        return prixNuit.multiply(BigDecimal.valueOf(nombreNuits))
                .setScale(2, RoundingMode.HALF_UP);
    }
    
    public static BigDecimal calculatePriceWithReduction(BigDecimal prixTotal, 
                                                         BigDecimal pourcentageReduction) {
        if (pourcentageReduction == null || pourcentageReduction.compareTo(BigDecimal.ZERO) == 0) {
            return prixTotal;
        }
        BigDecimal reduction = prixTotal.multiply(pourcentageReduction)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        return prixTotal.subtract(reduction).setScale(2, RoundingMode.HALF_UP);
    }
    
    private PriceCalculator() {
    }
}

package com.quicklodge.util;

import com.quicklodge.entity.enums.Badge;

public class BadgeCalculator {
    
    public static Badge calculateBadge(int pointsFidelite) {
        if (pointsFidelite >= 10000) {
            return Badge.DIAMANT;
        } else if (pointsFidelite >= 5000) {
            return Badge.PLATINE;
        } else if (pointsFidelite >= 2000) {
            return Badge.OR;
        } else if (pointsFidelite >= 500) {
            return Badge.ARGENT;
        } else if (pointsFidelite >= 100) {
            return Badge.BRONZE;
        } else {
            return Badge.NOUVEAU;
        }
    }
    
    private BadgeCalculator() {
    }
}

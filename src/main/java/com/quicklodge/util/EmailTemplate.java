package com.quicklodge.util;

public class EmailTemplate {
    
    public static String getReservationConfirmationTemplate(String nomVoyageur, 
                                                           String numeroReservation,
                                                           String nomEtablissement) {
        return String.format(
            "Bonjour %s,\n\n" +
            "Votre réservation a été confirmée.\n\n" +
            "Numéro de réservation: %s\n" +
            "Établissement: %s\n\n" +
            "Merci de votre confiance.\n\n" +
            "L'équipe QuickLodge",
            nomVoyageur, numeroReservation, nomEtablissement
        );
    }
    
    public static String getWelcomeTemplate(String nom) {
        return String.format(
            "Bonjour %s,\n\n" +
            "Bienvenue sur QuickLodge!\n\n" +
            "Nous sommes ravis de vous compter parmi nos utilisateurs.\n\n" +
            "L'équipe QuickLodge",
            nom
        );
    }
    
    private EmailTemplate() {
    }
}

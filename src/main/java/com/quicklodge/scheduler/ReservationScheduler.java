package com.quicklodge.scheduler;

import com.quicklodge.entity.Reservation;
import com.quicklodge.entity.enums.StatutReservation;
import com.quicklodge.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class ReservationScheduler {
    
    @Autowired
    private ReservationRepository reservationRepository;
    
    @Scheduled(cron = "0 0 0 * * ?") // Tous les jours à minuit
    public void updateReservationStatus() {
        LocalDate today = LocalDate.now();
        List<Reservation> reservations = reservationRepository.findByStatut(StatutReservation.CONFIRMEE);
        
        for (Reservation reservation : reservations) {
            if (reservation.getDateArrivee().isEqual(today) || 
                (reservation.getDateArrivee().isBefore(today) && 
                 reservation.getDateDepart().isAfter(today))) {
                reservation.setStatut(StatutReservation.EN_COURS);
                reservationRepository.save(reservation);
            } else if (reservation.getDateDepart().isBefore(today)) {
                reservation.setStatut(StatutReservation.TERMINEE);
                reservationRepository.save(reservation);
            }
        }
    }
}

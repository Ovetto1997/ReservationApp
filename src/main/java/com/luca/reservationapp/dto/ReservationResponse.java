package com.luca.reservationapp.dto;

import com.luca.reservationapp.model.Reservation;
import com.luca.reservationapp.model.ReservationType;

import java.time.LocalDateTime;

public record ReservationResponse(Long id, ReservationType type, LocalDateTime dateTime) {
    public static ReservationResponse from(Reservation reservation) {
        return new ReservationResponse(
                reservation.getId(),
                reservation.getType(),
                reservation.getDateTime()
        );
    }
}

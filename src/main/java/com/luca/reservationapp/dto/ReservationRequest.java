package com.luca.reservationapp.dto;

import com.luca.reservationapp.model.ReservationType;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record ReservationRequest(
        @NotNull ReservationType type,
        @NotNull @Future LocalDateTime dateTime
) {
}

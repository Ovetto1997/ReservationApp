package com.luca.reservationapp.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ReservationType {
    VISITA_GENERALE("Visita generale"),
    VISITA_CARDIOLOGICA("Visita cardiologica"),
    VISITA_DERMATOLOGICA("Visita dermatologica"),
    VISITA_ORTOPEDICA("Visita ortopedica"),
    VISITA_OCULISTICA("Visita oculistica"),
    VISITA_GINECOLOGICA("Visita ginecologica"),
    VISITA_PEDIATRICA("Visita pediatrica"),
    VISITA_NEUROLOGICA("Visita neurologica");


    private final String label;
}

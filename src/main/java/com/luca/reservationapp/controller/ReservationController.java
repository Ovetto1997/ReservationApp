package com.luca.reservationapp.controller;

import com.luca.reservationapp.dto.ReservationRequest;
import com.luca.reservationapp.dto.ReservationResponse;
import com.luca.reservationapp.service.ReservationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public ResponseEntity<ReservationResponse> create(
            @Valid @RequestBody ReservationRequest request,
            Principal principal
    ) {
        ReservationResponse response = reservationService.create(request, principal.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/me")
    public ResponseEntity<List<ReservationResponse>> findMine(Principal principal) {
        return ResponseEntity.ok(reservationService.findMine(principal.getName()));
    }


}

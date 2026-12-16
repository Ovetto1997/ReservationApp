package com.luca.reservationapp.service;

import com.luca.reservationapp.dto.ReservationRequest;
import com.luca.reservationapp.dto.ReservationResponse;
import com.luca.reservationapp.model.Reservation;
import com.luca.reservationapp.model.User;
import com.luca.reservationapp.repository.ReservationDao;
import com.luca.reservationapp.repository.UserDao;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationDao reservationDao;
    private final UserDao userDao;

    @Transactional
    public ReservationResponse create(ReservationRequest request, String mail) {
        User user = userDao.findByEmail(mail)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));

        LocalDateTime dateTime = request.dateTime().truncatedTo(ChronoUnit.MINUTES);
        if (reservationDao.existsByTypeAndDateTime(request.type(), dateTime)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Orario già prenotato");

        }
        Reservation reservation = new Reservation();
        reservation.setType(request.type());
        reservation.setDateTime(dateTime);
        reservation.setUser(user);
        try {
            return ReservationResponse.from(reservationDao.saveAndFlush(reservation));
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Orario già prenotato");
        }
    }

    @Transactional(readOnly = true)
    public List<ReservationResponse> findMine(String mail) {
        return reservationDao.findByUserEmailOrderByDateTimeAsc(mail).stream()
                .map(ReservationResponse::from)
                .toList();
    }


}

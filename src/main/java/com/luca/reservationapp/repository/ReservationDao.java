package com.luca.reservationapp.repository;

import com.luca.reservationapp.model.Reservation;
import com.luca.reservationapp.model.ReservationType;
import com.luca.reservationapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReservationDao extends JpaRepository<Reservation, Long> {

    boolean existsByTypeAndDateTime(ReservationType type, LocalDateTime dateTime);
    List<Reservation> findByUserEmailOrderByDateTimeAsc(String mail);
}

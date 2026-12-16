package com.luca.reservationapp.repository;

import com.luca.reservationapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserDao extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String mail);
    boolean existsByEmail(String mail);
}

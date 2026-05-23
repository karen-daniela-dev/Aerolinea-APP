package com.ejemplo.segundo.repository;


import com.ejemplo.segundo.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
}

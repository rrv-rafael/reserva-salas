package com.rrv.reservasalas.repository;

import com.rrv.reservasalas.entity.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
}

package com.rrv.reservasalas.repository;

import com.rrv.reservasalas.entity.Reserva;
import com.rrv.reservasalas.enums.StatusReserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    @Query("""
            SELECT COUNT(r) > 0
            FROM Reserva r
            WHERE r.sala.id = :salaId AND r.status = :status AND r.inicio < :fim AND r.fim > :inicio
            """)
    boolean existeConflito(Long salaId, StatusReserva status, LocalDateTime inicio, LocalDateTime fim);
}

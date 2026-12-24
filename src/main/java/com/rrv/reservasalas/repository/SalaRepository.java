package com.rrv.reservasalas.repository;

import com.rrv.reservasalas.entity.Sala;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalaRepository extends JpaRepository<Sala, Long> {
    boolean existsByPredioAndNumero(String predio, String numero);
}

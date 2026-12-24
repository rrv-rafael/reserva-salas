package com.rrv.reservasalas.service;

import com.rrv.reservasalas.dto.SalaRequest;
import com.rrv.reservasalas.dto.SalaResponse;
import com.rrv.reservasalas.entity.Sala;
import com.rrv.reservasalas.repository.SalaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SalaService {
    private final SalaRepository salaRepository;

    public SalaResponse criar(SalaRequest salaRequest) {
        var sala = new Sala(salaRequest.numero(), salaRequest.capacidade(), salaRequest.predio());

        if (salaRepository.existsByPredioAndNumero(sala.getPredio(), sala.getNumero())) {
            throw new IllegalArgumentException("Já existe uma sala com este número neste prédio");
        }

        return SalaResponse.from(salaRepository.save(sala));
    }

    public SalaResponse obter(Long id) {
        var sala = salaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sala não encontrada"));

        return SalaResponse.from(sala);
    }

    public List<SalaResponse> listar() {
        List<Sala> salas = salaRepository.findAll();

        return salas.stream().map(SalaResponse::from).toList();
    }
}

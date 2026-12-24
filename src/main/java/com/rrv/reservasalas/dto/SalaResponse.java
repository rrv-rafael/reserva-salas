package com.rrv.reservasalas.dto;

import com.rrv.reservasalas.entity.Sala;

public record SalaResponse(
        Long id,
        String numero,
        int capacidade,
        String predio,
        boolean ativo
) {
    public static SalaResponse from(Sala sala) {
        return new SalaResponse(sala.getId(), sala.getNumero(), sala.getCapacidade(), sala.getPredio(), sala.isAtivo());
    }
}

package com.rrv.reservasalas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record SalaRequest(
        @NotBlank(message = "O número da sala é obrigatório")
        @Size(max = 20, message = "O número da sala deve ter no máximo 20 caracteres")
        String numero,
        @NotNull(message = "A capacidade é obrigatória")
        @Positive(message = "A capacidade deve ser maior que zero")
        Integer capacidade,
        @NotBlank(message = "O prédio da sala é obrigatório")
        @Size(max = 50, message = "O prédio deve ter no máximo 50 caracteres")
        String predio
) {
}

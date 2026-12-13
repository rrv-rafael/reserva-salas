package com.rrv.reservasalas.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Sala {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;

    private int capacidade;

    private String predio;

    private boolean ativo;

    public Sala(String numero, int capacidade, String predio) {
        if (numero == null || numero.isBlank()) {
            throw new IllegalArgumentException("Número da sala é obrigatório");
        }

        if (predio == null || predio.isBlank()) {
            throw new IllegalArgumentException("Prédio é obrigatório");
        }

        if (capacidade <= 0) {
            throw new IllegalArgumentException("Capacidade deve ser maior que zero");
        }

        this.numero = numero.strip();
        this.capacidade = capacidade;
        this.predio = predio.strip();
        this.ativo = true;
    }
}

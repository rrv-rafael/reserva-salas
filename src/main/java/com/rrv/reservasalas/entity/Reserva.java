package com.rrv.reservasalas.entity;

import com.rrv.reservasalas.enums.StatusReserva;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime inicio;

    private LocalDateTime fim;

    private int quantidadePessoas;

    @Enumerated(EnumType.STRING)
    private StatusReserva status;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "sala_id")
    private Sala sala;

    public Reserva(int quantidadePessoas, LocalDateTime inicio, LocalDateTime fim, Usuario usuario, Sala sala) {
        if (inicio == null || fim == null) {
            throw new IllegalArgumentException("Início e fim da reserva são obrigatórios");
        }

        if (inicio.isAfter(fim)) {
            throw new IllegalArgumentException("O início não pode ser depois do fim");
        }

        if (inicio.isEqual(fim)) {
            throw new IllegalArgumentException("O início e fim não podem ser iguais");
        }

        if (quantidadePessoas <= 0) {
            throw new IllegalArgumentException("A quantidade de pessoas deve ser maior que zero");
        }

        if (usuario == null) {
            throw new IllegalArgumentException("Usuário é obrigatório");
        }

        if (sala == null) {
            throw new IllegalArgumentException("Sala é obrigatória");
        }

        if (!sala.isAtivo()) {
            throw new IllegalArgumentException("Não é possível reservar uma sala inativa");
        }

        if (quantidadePessoas > sala.getCapacidade()) {
            throw new IllegalArgumentException("Quantidade de pessoas excede a capacidade da sala");
        }

        this.quantidadePessoas = quantidadePessoas;
        this.status = StatusReserva.ATIVA;
        this.inicio = inicio;
        this.fim = fim;
        this.usuario = usuario;
        this.sala = sala;
    }

    public void cancelar() {
        if (this.status != StatusReserva.ATIVA) {
            throw new IllegalStateException("Apenas reservas ativas podem ser canceladas");
        }

        this.status = StatusReserva.CANCELADA;
    }
}

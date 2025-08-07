package com.fiap.tecChallenge.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Getter
@Setter
public class Restaurante {

    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private String nome;
    private String endereco;
    private String tipoCozinha;
    private LocalTime horarioFuncionamento;
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;
}

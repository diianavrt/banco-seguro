package com.diianavrt.banco.seguro;

import jakarta.persistence.*;

@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String correo;

    @Column(nullable = false)
    private String passwordHash;

    private String rol = "CLIENTE";
    private int intentosFallidos = 0;
}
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
    protected Usuario() {}

    public Usuario(String correo, String passwordHash) {
        this.correo = correo;
        this.passwordHash = passwordHash;
    }
    public String getPasswordHash() { return passwordHash; }
    public boolean estaBloqueado() { return intentosFallidos >= 5; }
    public void registrarFallo() { intentosFallidos++; }
    public void reiniciarIntentos() { intentosFallidos = 0; }
}
package com.diianavrt.banco.seguro;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Entity
public class Bitacora {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime fecha;
    private String usuario;
    private String ip;
    private boolean exito;

    protected Bitacora() {}

    public Bitacora(String usuario, String ip, boolean exito) {
        this.fecha = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS);
        this.usuario = usuario;
        this.ip = ip;
        this.exito = exito;
    }
}
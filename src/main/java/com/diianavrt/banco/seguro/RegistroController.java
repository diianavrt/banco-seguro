package com.diianavrt.banco.seguro;

import java.nio.charset.StandardCharsets;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
public class RegistroController {
    private final UsuarioRepository usuarios;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public RegistroController(UsuarioRepository usuarios) {
        this.usuarios = usuarios;
    }

    record Registro(String correo, String password) {}

    @PostMapping("/registro")
    public ResponseEntity<String> registrar(@RequestBody Registro datos) {
        if (datos.correo() == null || !datos.correo().contains("@")
                || datos.password() == null || datos.password().length() < 8
                || datos.password().getBytes(StandardCharsets.UTF_8).length > 72) {
            return ResponseEntity.badRequest().body("Datos no validos");
        }
        if (usuarios.findByCorreo(datos.correo()).isPresent()) {
            return ResponseEntity.status(409).body("No se pudo registrar");
        }
        usuarios.save(new Usuario(datos.correo(), encoder.encode(datos.password())));
        return ResponseEntity.status(201).body("Usuario registrado");
    }
}
package com.diianavrt.banco.seguro;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
public class LoginController {
    private final UsuarioRepository usuarios;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public LoginController(UsuarioRepository usuarios) {
        this.usuarios = usuarios;
    }

    record Login(String correo, String password) {}

    @PostMapping("/login")
    public ResponseEntity<String> entrar(@RequestBody Login datos) {
        Usuario u = usuarios.findByCorreo(datos.correo()).orElse(null);
        if (u == null || u.estaBloqueado() || datos.password() == null) {
            return ResponseEntity.status(401).body("Acceso denegado");
        }
        if (!encoder.matches(datos.password(), u.getPasswordHash())) {
            u.registrarFallo();
            usuarios.save(u);
            return ResponseEntity.status(401).body("Acceso denegado");
        }
        u.reiniciarIntentos();
        usuarios.save(u);
        return ResponseEntity.ok("Acceso correcto");
    }
}
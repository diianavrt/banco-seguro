package com.diianavrt.banco.seguro;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
public class LoginController {
    private final UsuarioRepository usuarios;
    private final BitacoraRepository bitacora;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public LoginController(UsuarioRepository usuarios, BitacoraRepository bitacora) {
        this.usuarios = usuarios;
        this.bitacora = bitacora;
    }

    record Login(String correo, String password) {}

    @PostMapping("/login")
    public ResponseEntity<String> entrar(@RequestBody Login datos, HttpServletRequest request) {
        Usuario u = usuarios.findByCorreo(datos.correo()).orElse(null);
        boolean valido = u != null && !u.estaBloqueado() && datos.password() != null
                && encoder.matches(datos.password(), u.getPasswordHash());

        bitacora.save(new Bitacora(datos.correo(), request.getRemoteAddr(), valido));

        if (u != null && !u.estaBloqueado()) {
            if (valido) u.reiniciarIntentos();
            else u.registrarFallo();
            usuarios.save(u);
        }
        return valido
                ? ResponseEntity.ok("Acceso correcto")
                : ResponseEntity.status(401).body("Acceso denegado");
    }
}
package com.bruno.authsystem.auth;

import com.bruno.authsystem.user.Usuario;
import java.time.LocalDateTime;

public record AuthResponse(Long id, String nome, String email, LocalDateTime criadoEm) {

    public static AuthResponse fromUsuario(Usuario usuario) {
        return new AuthResponse(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getCriadoEm()
        );
    }
}

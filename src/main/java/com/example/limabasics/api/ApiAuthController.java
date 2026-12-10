package com.example.limabasics.api;

import com.example.limabasics.dto.UsuarioDTO;
import com.example.limabasics.entities.Usuario;
import com.example.limabasics.services.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class ApiAuthController {

    private final UsuarioService usuarioService;
    private final PasswordEncoder passwordEncoder;

    public ApiAuthController(UsuarioService usuarioService, PasswordEncoder passwordEncoder) {
        this.usuarioService = usuarioService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginApi(
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            HttpSession session) {

        Map<String, Object> response = new HashMap<>();
        Optional<Usuario> usuarioOpt = usuarioService.buscarPorEmail(email);

        if (usuarioOpt.isEmpty()) {
            response.put("success", false);
            response.put("message", "El correo '" + email + "' no está registrado.");
            return ResponseEntity.status(401).body(response);
        }

        Usuario usuario = usuarioOpt.get();
        String almacenado = usuario.getPassword();
        boolean passwordValida = almacenado != null && (almacenado.startsWith("$2")
                ? passwordEncoder.matches(password, almacenado)
                : almacenado.equals(password));

        if (!passwordValida) {
            response.put("success", false);
            response.put("message", "La contraseña ingresada es incorrecta.");
            return ResponseEntity.status(401).body(response);
        }

        session.setAttribute("usuarioId", usuario.getId());
        session.setAttribute("usuarioNombre", usuario.getNombre());
        session.setAttribute("usuarioEmail", usuario.getEmail());
        session.setAttribute("usuarioRol", usuario.getRol());

        ResponseCookie cookie = ResponseCookie.from("AUTH_TOKEN", "user-" + usuario.getId())
                .httpOnly(true)
                .secure(true)
                .path("/")
                .maxAge(3600)
                .sameSite("Lax")
                .build();

        response.put("success", true);
        response.put("message", "¡Inicio de sesión exitoso!");
        response.put("nombre", usuario.getNombre());
        response.put("rol", usuario.getRol());

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(response);
    }

    @GetMapping("/perfil/{id}")
    public ResponseEntity<UsuarioDTO> obtenerPerfil(@PathVariable Long id) {
        Optional<Usuario> usuarioOpt = usuarioService.buscarPorId(id);

        if (usuarioOpt.isPresent()) {
            Usuario usuarioReal = usuarioOpt.get();
            UsuarioDTO usuarioSeguro = UsuarioDTO.desdeEntidad(usuarioReal);
            return ResponseEntity.ok(usuarioSeguro);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
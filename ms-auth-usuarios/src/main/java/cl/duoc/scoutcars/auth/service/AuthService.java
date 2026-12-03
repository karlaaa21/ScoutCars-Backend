package cl.duoc.scoutcars.auth.service;

import cl.duoc.scoutcars.auth.dto.*;
import cl.duoc.scoutcars.auth.model.*;
import cl.duoc.scoutcars.auth.repository.*;
import cl.duoc.scoutcars.auth.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Value("${jwt.refresh-expiration}")
    private long refreshExpiration;

    @Transactional
    public AuthResponse register(RegisterRequest req) {
        if (usuarioRepository.existsByCorreo(req.getCorreo())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El correo ya está registrado");
        }
        if (usuarioRepository.existsByRun(req.getRun().toUpperCase())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El RUN ya está registrado");
        }

        Usuario nuevo = Usuario.builder()
                .run(req.getRun().toUpperCase())
                .nombre(req.getNombre())
                .apellidos(req.getApellidos())
                .correo(req.getCorreo().toLowerCase())
                .password(passwordEncoder.encode(req.getPassword()))
                .telefono(req.getTelefono())
                .region(req.getRegion())
                .comuna(req.getComuna())
                .direccion(req.getDireccion())
                .rol(Rol.CLIENTE)
                .build();

        Usuario guardado = usuarioRepository.save(nuevo);
        String accessToken = jwtService.generateToken(guardado);
        RefreshToken refreshToken = createOrUpdateRefreshToken(guardado);

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken.getToken())
                .tokenType("Bearer")
                .usuario(guardado)
                .build();
    }

    @Transactional
    public AuthResponse login(LoginRequest req) {
        Usuario usuario = usuarioRepository.findByCorreo(req.getCorreo().toLowerCase())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales incorrectas"));

        if (!passwordEncoder.matches(req.getPassword(), usuario.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales incorrectas");
        }

        String accessToken = jwtService.generateToken(usuario);
        RefreshToken refreshToken = createOrUpdateRefreshToken(usuario);

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken.getToken())
                .tokenType("Bearer")
                .usuario(usuario)
                .build();
    }

    @Transactional
    public AuthResponse refreshToken(RefreshTokenRequest req) {
        RefreshToken rt = refreshTokenRepository.findByToken(req.getRefreshToken())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Refresh token inválido"));

        if (rt.getExpiryDate().isBefore(Instant.now())) {
            refreshTokenRepository.delete(rt);
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Refresh token expirado. Inicie sesión nuevamente");
        }

        Usuario usuario = rt.getUsuario();
        String newAccessToken = jwtService.generateToken(usuario);

        return AuthResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(rt.getToken())
                .tokenType("Bearer")
                .usuario(usuario)
                .build();
    }

    private RefreshToken createOrUpdateRefreshToken(Usuario usuario) {
        RefreshToken rt = refreshTokenRepository.findByUsuario(usuario)
                .orElse(RefreshToken.builder().usuario(usuario).build());
        rt.setToken(UUID.randomUUID().toString());
        rt.setExpiryDate(Instant.now().plusMillis(refreshExpiration));
        return refreshTokenRepository.save(rt);
    }
}
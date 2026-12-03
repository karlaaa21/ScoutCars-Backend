package cl.duoc.scoutcars.auth.service;

import cl.duoc.scoutcars.auth.dto.UsuarioAdminRequest;
import cl.duoc.scoutcars.auth.model.Usuario;
import cl.duoc.scoutcars.auth.repository.RefreshTokenRepository;
import cl.duoc.scoutcars.auth.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Usuario obtenerPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
    }

    public Usuario crear(UsuarioAdminRequest req) {
        if (usuarioRepository.existsByCorreo(req.getCorreo())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El correo ya existe");
        }
        if (usuarioRepository.existsByRun(req.getRun().toUpperCase())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El RUN ya existe");
        }
        if (req.getPassword() == null || req.getPassword().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La contraseña es obligatoria");
        }

        Usuario u = Usuario.builder()
                .run(req.getRun().toUpperCase())
                .nombre(req.getNombre())
                .apellidos(req.getApellidos())
                .correo(req.getCorreo().toLowerCase())
                .password(passwordEncoder.encode(req.getPassword()))
                .telefono(req.getTelefono())
                .region(req.getRegion())
                .comuna(req.getComuna())
                .direccion(req.getDireccion())
                .rol(req.getRol())
                .build();
        return usuarioRepository.save(u);
    }

    public Usuario actualizar(Long id, UsuarioAdminRequest req) {
        Usuario existente = obtenerPorId(id);
        existente.setRun(req.getRun().toUpperCase());
        existente.setNombre(req.getNombre());
        existente.setApellidos(req.getApellidos());
        existente.setCorreo(req.getCorreo().toLowerCase());
        existente.setTelefono(req.getTelefono());
        existente.setRegion(req.getRegion());
        existente.setComuna(req.getComuna());
        existente.setDireccion(req.getDireccion());
        existente.setRol(req.getRol());

        if (req.getPassword() != null && !req.getPassword().isBlank()) {
            existente.setPassword(passwordEncoder.encode(req.getPassword()));
        }
        return usuarioRepository.save(existente);
    }

    @Transactional
    public void eliminar(Long id) {
        Usuario existente = obtenerPorId(id);
        refreshTokenRepository.deleteByUsuario(existente);
        usuarioRepository.delete(existente);
    }
}
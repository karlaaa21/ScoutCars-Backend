package cl.duoc.scoutcars.auth.config;

import cl.duoc.scoutcars.auth.model.Rol;
import cl.duoc.scoutcars.auth.model.Usuario;
import cl.duoc.scoutcars.auth.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!usuarioRepository.existsByCorreo("admin@duoc.cl")) {
            usuarioRepository.save(Usuario.builder()
                    .run("111111111")
                    .nombre("Administrador")
                    .apellidos("ScoutCars")
                    .correo("admin@duoc.cl")
                    .password(passwordEncoder.encode("admin123"))
                    .telefono("912345678")
                    .region("Región Metropolitana de Santiago")
                    .comuna("San Miguel")
                    .direccion("Gran Avenida 4500")
                    .rol(Rol.ADMIN)
                    .build());
        }

        if (!usuarioRepository.existsByCorreo("vendedor@duoc.cl")) {
            usuarioRepository.save(Usuario.builder()
                    .run("222222222")
                    .nombre("Carlos")
                    .apellidos("Vendedor")
                    .correo("vendedor@duoc.cl")
                    .password(passwordEncoder.encode("vend123"))
                    .telefono("987654321")
                    .region("Región Metropolitana de Santiago")
                    .comuna("Santiago")
                    .direccion("Alameda 1234")
                    .rol(Rol.VENDEDOR)
                    .build());
        }

        if (!usuarioRepository.existsByCorreo("cliente@gmail.com")) {
            usuarioRepository.save(Usuario.builder()
                    .run("19011022K")
                    .nombre("Claudio")
                    .apellidos("Cliente")
                    .correo("cliente@gmail.com")
                    .password(passwordEncoder.encode("clie123"))
                    .telefono("955554444")
                    .region("Región Metropolitana de Santiago")
                    .comuna("La Cisterna")
                    .direccion("Av. Ossa 890")
                    .rol(Rol.CLIENTE)
                    .build());
        }
    }
}
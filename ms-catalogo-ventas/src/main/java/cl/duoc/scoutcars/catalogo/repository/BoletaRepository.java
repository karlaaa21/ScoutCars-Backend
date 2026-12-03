package cl.duoc.scoutcars.catalogo.repository;

import cl.duoc.scoutcars.catalogo.model.Boleta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BoletaRepository extends JpaRepository<Boleta, Long> {
    List<Boleta> findByUsuarioCorreoOrderByFechaDesc(String usuarioCorreo);
    List<Boleta> findAllByOrderByFechaDesc();
}
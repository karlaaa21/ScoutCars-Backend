package cl.duoc.scoutcars.catalogo.service;

import cl.duoc.scoutcars.catalogo.dto.CompraRequest;
import cl.duoc.scoutcars.catalogo.dto.ItemCompraRequest;
import cl.duoc.scoutcars.catalogo.model.*;
import cl.duoc.scoutcars.catalogo.repository.BoletaRepository;
import cl.duoc.scoutcars.catalogo.repository.ProductoRepository;
import cl.duoc.scoutcars.catalogo.security.JwtUserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BoletaService {

    private final BoletaRepository boletaRepository;
    private final ProductoRepository productoRepository;

    @Transactional
    public Boleta generarCompra(CompraRequest req, JwtUserPrincipal usuario) {
        Boleta boleta = Boleta.builder()
                .numeroOrden("ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                .fecha(LocalDateTime.now())
                .usuarioId(usuario.getId())
                .usuarioCorreo(usuario.getCorreo())
                .usuarioNombre(usuario.getNombre())
                .region(req.getRegion())
                .comuna(req.getComuna())
                .direccionEntrega(req.getDireccionEntrega())
                .estado("PAGADA")
                .detalles(new ArrayList<>())
                .build();

        double total = 0.0;

        for (ItemCompraRequest item : req.getItems()) {
            Producto prod = productoRepository.findById(item.getProductoId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto ID " + item.getProductoId() + " no existe"));

            if (prod.getStock() < item.getCantidad()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Stock insuficiente para " + prod.getNombre());
            }

            prod.setStock(prod.getStock() - item.getCantidad());
            productoRepository.save(prod);

            double subtotal = prod.getPrecio() * item.getCantidad();
            total += subtotal;

            DetalleBoleta detalle = DetalleBoleta.builder()
                    .boleta(boleta)
                    .producto(prod)
                    .cantidad(item.getCantidad())
                    .precioUnitario(prod.getPrecio())
                    .subtotal(subtotal)
                    .build();

            boleta.getDetalles().add(detalle);
        }

        boleta.setTotal(total);
        return boletaRepository.save(boleta);
    }

    public List<Boleta> listarTodas() {
        return boletaRepository.findAllByOrderByFechaDesc();
    }

    public List<Boleta> listarPorUsuario(String correo) {
        return boletaRepository.findByUsuarioCorreoOrderByFechaDesc(correo);
    }
}
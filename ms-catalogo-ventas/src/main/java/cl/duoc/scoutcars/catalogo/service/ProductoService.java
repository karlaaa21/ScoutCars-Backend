package cl.duoc.scoutcars.catalogo.service;

import cl.duoc.scoutcars.catalogo.dto.ProductoRequest;
import cl.duoc.scoutcars.catalogo.model.Categoria;
import cl.duoc.scoutcars.catalogo.model.Producto;
import cl.duoc.scoutcars.catalogo.repository.CategoriaRepository;
import cl.duoc.scoutcars.catalogo.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public List<Producto> listarCriticos() {
        return productoRepository.findAll().stream()
                .filter(Producto::isStockBajo)
                .toList();
    }

    public Producto obtenerPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehículo no encontrado"));
    }

    public Producto crear(ProductoRequest req) {
        if (productoRepository.existsByCodigo(req.getCodigo().toUpperCase())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El código de producto ya existe");
        }
        Categoria cat = resolverCategoria(req.getCategoriaId());

        Producto p = Producto.builder()
                .codigo(req.getCodigo().toUpperCase())
                .nombre(req.getNombre())
                .descripcion(req.getDescripcion())
                .precio(req.getPrecio())
                .stock(req.getStock())
                .stockCritico(req.getStockCritico() != null ? req.getStockCritico() : 3)
                .img(req.getImg() != null && !req.getImg().isBlank() ? req.getImg() : "src/assets/img/bmw_m3.jpg")
                .categoria(cat)
                .build();
        return productoRepository.save(p);
    }

    public Producto actualizar(Long id, ProductoRequest req) {
        Producto existente = obtenerPorId(id);
        Categoria cat = resolverCategoria(req.getCategoriaId());

        existente.setCodigo(req.getCodigo().toUpperCase());
        existente.setNombre(req.getNombre());
        existente.setDescripcion(req.getDescripcion());
        existente.setPrecio(req.getPrecio());
        existente.setStock(req.getStock());
        existente.setStockCritico(req.getStockCritico() != null ? req.getStockCritico() : 3);
        if (req.getImg() != null && !req.getImg().isBlank()) {
            existente.setImg(req.getImg());
        }
        if (cat != null) {
            existente.setCategoria(cat);
        }
        return productoRepository.save(existente);
    }

    public void eliminar(Long id) {
        Producto existente = obtenerPorId(id);
        productoRepository.delete(existente);
    }

    private Categoria resolverCategoria(Long categoriaId) {
        if (categoriaId != null) {
            return categoriaRepository.findById(categoriaId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoría no encontrada"));
        }
        return categoriaRepository.findAll().stream().findFirst().orElse(null);
    }
}
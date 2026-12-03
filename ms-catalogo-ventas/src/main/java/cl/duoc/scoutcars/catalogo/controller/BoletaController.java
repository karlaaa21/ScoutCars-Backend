package cl.duoc.scoutcars.catalogo.controller;

import cl.duoc.scoutcars.catalogo.dto.CompraRequest;
import cl.duoc.scoutcars.catalogo.model.Boleta;
import cl.duoc.scoutcars.catalogo.security.JwtUserPrincipal;
import cl.duoc.scoutcars.catalogo.service.BoletaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/boletas")
@RequiredArgsConstructor
@Tag(name = "Boletas y Órdenes", description = "Checkout de compras y consulta de historial")
public class BoletaController {

    private final BoletaService boletaService;

    @PostMapping
    @Operation(summary = "Procesar compra y emitir boleta")
    public ResponseEntity<Boleta> comprar(@Valid @RequestBody CompraRequest request,
                                          @AuthenticationPrincipal JwtUserPrincipal usuario) {
        return ResponseEntity.status(HttpStatus.CREATED).body(boletaService.generarCompra(request, usuario));
    }

    @GetMapping
    @Operation(summary = "Listar todas las boletas (ADMIN y VENDEDOR)")
    public ResponseEntity<List<Boleta>> listarTodas() {
        return ResponseEntity.ok(boletaService.listarTodas());
    }

    @GetMapping("/mis-compras")
    @Operation(summary = "Obtener historial de compras del usuario autenticado")
    public ResponseEntity<List<Boleta>> misCompras(@AuthenticationPrincipal JwtUserPrincipal usuario) {
        return ResponseEntity.ok(boletaService.listarPorUsuario(usuario.getCorreo()));
    }
}
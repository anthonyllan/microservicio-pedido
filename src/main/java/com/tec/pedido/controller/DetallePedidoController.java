package com.tec.pedido.controller;

import com.tec.pedido.dto.DetallePedidoDto;
import com.tec.pedido.service.DetallePedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin("*")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/detalle-pedido")
public class DetallePedidoController {

    private final DetallePedidoService detallePedidoService;

    @PostMapping
    public ResponseEntity<List<DetallePedidoDto>> registrarDetallesPedido(@RequestBody List<DetallePedidoDto> detalles) {
        List<DetallePedidoDto> guardados = detalles.stream()
            .map(detallePedidoService::registrarDetallePedido)
            .collect(Collectors.toList());
        return new ResponseEntity<>(guardados, HttpStatus.CREATED);
    }

    // Obtener detalles de un pedido por idPedido
    @GetMapping("/pedido/{idPedido}")
    public ResponseEntity<List<DetallePedidoDto>> obtenerDetallesPorPedido(@PathVariable Long idPedido) {
        List<DetallePedidoDto> detalles = detallePedidoService.obtenerDetallesPorPedido(idPedido);
        return ResponseEntity.ok(detalles);
    }
}
package com.tec.pedido.controller;

import com.tec.pedido.dto.VentaDto;
import com.tec.pedido.service.VentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    private final VentaService ventaService;

    // Registrar una venta (solo si en algún caso requieres hacerlo manualmente)
    @PostMapping
    public ResponseEntity<VentaDto> registrarVenta(@RequestBody VentaDto ventaDto) {
        VentaDto ventaCreada = ventaService.registrarVenta(ventaDto);
        return ResponseEntity.ok(ventaCreada);
    }

    // Obtener todas las ventas
    @GetMapping
    public ResponseEntity<List<VentaDto>> obtenerTodasVentas() {
        List<VentaDto> ventas = ventaService.obtenerTodasVentas();
        return ResponseEntity.ok(ventas);
    }

    // Obtener ventas realizadas por un empleado/cajero específico
    @GetMapping("/empleado/{idEmpleado}")
    public ResponseEntity<List<VentaDto>> obtenerVentasPorEmpleado(@PathVariable Long idEmpleado) {
        List<VentaDto> ventas = ventaService.obtenerVentasPorEmpleado(idEmpleado);
        return ResponseEntity.ok(ventas);
    }

    // Obtener venta por ID de pedido
    @GetMapping("/pedido/{idPedido}")
    public ResponseEntity<VentaDto> obtenerVentaPorPedido(@PathVariable Long idPedido) {
        VentaDto venta = ventaService.obtenerVentaPorPedido(idPedido);
        return ResponseEntity.ok(venta);
    }
}
package com.tec.pedido.controller;

import com.tec.pedido.dto.PedidoDto;
import com.tec.pedido.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@CrossOrigin("*")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {
	
    private final PedidoService pedidoService;

    // Registrar pedido (cajero o cliente)
    @PostMapping
    public ResponseEntity<PedidoDto> registrarPedido(@RequestBody PedidoDto pedidoDto) {
        PedidoDto pedidoCreado = pedidoService.registrarPedido(pedidoDto);
        return new ResponseEntity<>(pedidoCreado, HttpStatus.CREATED);
    }

    // Cambiar estado del pedido
    @PutMapping("/{id}/estado")
    public ResponseEntity<PedidoDto> cambiarEstadoPedido(
            @PathVariable Long id,
            @RequestBody Map<String, String> body
    ) {
        System.out.println("[PedidoController] Solicitud para cambiar estado recibida:");
        System.out.println("ID del pedido: " + id);

        String nuevoEstado = body.get("estado");
        System.out.println("Nuevo estado recibido: " + nuevoEstado);

        try {
            PedidoDto pedidoActualizado = pedidoService.cambiarEstadoPedido(id, nuevoEstado);
            System.out.println("✅ [PedidoController] Estado actualizado correctamente a: " + nuevoEstado);
            return ResponseEntity.ok(pedidoActualizado);
        } catch (Exception e) {
            System.err.println("❌ [PedidoController] Error al cambiar estado del pedido " + id + ": " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    


    // Obtener pedido por ID
    @GetMapping("/{id}")
    public ResponseEntity<PedidoDto> obtenerPedidoPorId(@PathVariable Long id) {
        PedidoDto pedido = pedidoService.obtenerPedidoPorId(id);
        return ResponseEntity.ok(pedido);
    }

    // Obtener historial de pedidos por cliente
    @GetMapping("/cliente/{idCliente}")
    public ResponseEntity<List<PedidoDto>> obtenerPedidosPorCliente(@PathVariable Long idCliente) {
        return ResponseEntity.ok(pedidoService.obtenerPedidosPorCliente(idCliente));
    }

    // Obtener solo pedidos locales
    @GetMapping("/locales")
    public ResponseEntity<List<PedidoDto>> obtenerPedidosLocales() {
        return ResponseEntity.ok(pedidoService.obtenerPedidosLocales());
    }
    
    // Obtener solo pedidos en línea
    @GetMapping("/enlinea")
    public ResponseEntity<List<PedidoDto>> obtenerPedidosEnLinea() {
        return ResponseEntity.ok(pedidoService.obtenerPedidosEnLinea());
    }

    // Obtener todos los pedidos
    @GetMapping
    public ResponseEntity<List<PedidoDto>> obtenerTodosPedidos() {
        return ResponseEntity.ok(pedidoService.obtenerTodosPedidos());
    }
    
    @GetMapping("/cliente/{idCliente}/enproceso")
    public ResponseEntity<List<PedidoDto>> obtenerPedidosEnProcesoPorCliente(@PathVariable Long idCliente) {
        List<PedidoDto> pedidosEnProceso = pedidoService.obtenerPedidosEnProcesoPorCliente(idCliente);
        return ResponseEntity.ok(pedidosEnProceso);
    }
}

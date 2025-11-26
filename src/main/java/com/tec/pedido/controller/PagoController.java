package com.tec.pedido.controller;

import com.tec.pedido.dto.PagoDto;
import com.tec.pedido.service.PagoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@CrossOrigin("*")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/pagos")
public class PagoController {

    private final PagoService pagoService;

    @PostMapping
    public ResponseEntity<PagoDto> registrarPago(@RequestBody PagoDto pagoDto) {
        PagoDto guardado = pagoService.registrarPago(pagoDto);
        return new ResponseEntity<>(guardado, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PagoDto> obtenerPagoPorId(@PathVariable Long id) {
        PagoDto pago = pagoService.obtenerPagoPorId(id);
        return ResponseEntity.ok(pago);
    }

    @GetMapping("/pedido/{idPedido}")
    public ResponseEntity<List<PagoDto>> obtenerPagosPorPedido(@PathVariable Long idPedido) {
        List<PagoDto> pagos = pagoService.obtenerPagosPorPedido(idPedido);
        return ResponseEntity.ok(pagos);
    }

    @GetMapping
    public ResponseEntity<List<PagoDto>> obtenerTodosPagos() {
        List<PagoDto> pagos = pagoService.obtenerTodosPagos();
        return ResponseEntity.ok(pagos);
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<Void> actualizarEstadoPago(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String nuevoEstado = body.get("estado");
        pagoService.actualizarEstadoPago(id, nuevoEstado);
        return ResponseEntity.ok().build();
    }
}
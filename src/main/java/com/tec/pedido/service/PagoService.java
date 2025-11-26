package com.tec.pedido.service;

import com.tec.pedido.dto.PagoDto;
import java.util.List;

public interface PagoService {
    PagoDto registrarPago(PagoDto pagoDto);
    PagoDto obtenerPagoPorId(Long id);
    List<PagoDto> obtenerPagosPorPedido(Long idPedido);
    List<PagoDto> obtenerTodosPagos();
    void actualizarEstadoPago(Long idPago, String nuevoEstado);
}
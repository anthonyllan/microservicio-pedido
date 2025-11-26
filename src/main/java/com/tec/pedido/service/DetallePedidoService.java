package com.tec.pedido.service;

import com.tec.pedido.dto.DetallePedidoDto;
import java.util.List;

public interface DetallePedidoService {
    DetallePedidoDto registrarDetallePedido(DetallePedidoDto detallePedidoDto);
    List<DetallePedidoDto> obtenerDetallesPorPedido(Long idPedido);
}
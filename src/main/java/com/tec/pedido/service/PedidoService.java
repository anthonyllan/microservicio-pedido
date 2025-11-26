package com.tec.pedido.service;

import com.tec.pedido.dto.PedidoDto;
import java.util.List;

public interface PedidoService {
    PedidoDto registrarPedido(PedidoDto pedidoDto);
    PedidoDto cambiarEstadoPedido(Long idPedido, String nuevoEstado);
    PedidoDto obtenerPedidoPorId(Long idPedido);
    List<PedidoDto> obtenerPedidosPorCliente(Long idCliente);
    List<PedidoDto> obtenerTodosPedidos();
    List<PedidoDto> obtenerPedidosLocales();
    List<PedidoDto> obtenerPedidosEnLinea();
    List<PedidoDto> obtenerPedidosEnProcesoPorCliente(Long idCliente); // Nuevo método
}
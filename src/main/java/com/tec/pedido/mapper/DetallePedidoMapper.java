package com.tec.pedido.mapper;

import com.tec.pedido.dto.DetallePedidoDto;
import com.tec.pedido.entity.DetallePedido;

public class DetallePedidoMapper {
    
    public static DetallePedidoDto mapToPedidoDto(DetallePedido detallePedido) {
        if (detallePedido == null) {
            return null;
        } else {
            return new DetallePedidoDto(
                detallePedido.getId(),
                PedidoMapper.mapToPedidoDto(detallePedido.getIdPedido()),
                detallePedido.getIdProducto(),
                detallePedido.getCantidad()
            );
        }
    }
    
    public static DetallePedido mapToPedido(DetallePedidoDto detallePedidoDto) {
        if (detallePedidoDto == null) {
            return null;
        } else {
            return new DetallePedido(
                detallePedidoDto.getId(),
                PedidoMapper.mapToPedido(detallePedidoDto.getIdPedido()),
                detallePedidoDto.getIdProducto(),
                detallePedidoDto.getCantidad()
            );
        }
    }
}
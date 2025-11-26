package com.tec.pedido.mapper;

import java.time.LocalDateTime;
import java.time.ZoneId;
import com.tec.pedido.dto.PedidoDto;
import com.tec.pedido.entity.Pedido;

public class PedidoMapper {

    public static PedidoDto mapToPedidoDto(Pedido pedido) {
        if (pedido == null) {
            return null;
        }
        
        return new PedidoDto(
            pedido.getId(),
            pedido.getIdCliente(),
            pedido.getIdEmpleado(), // ✅ AGREGADO
            pedido.getFechaCreacion(),
            pedido.getEstadoPedido(),
            pedido.getTipoEntrega(),
            pedido.getEnLinea(),
            pedido.getCalle(),
            pedido.getNumeroExterior(),
            pedido.getNumeroInterior(),
            pedido.getColonia(),
            pedido.getCiudad(),
            pedido.getEstadoDireccion(),
            pedido.getCodigoPostal(),
            pedido.getReferenciasEntrega(),
            pedido.getNumeroTelefono()
        );
    }
    
    public static Pedido mapToPedido(PedidoDto pedidoDto) {
        if (pedidoDto == null) {
            return null;
        }
        
        // Si fechaCreacion es null, usar fecha actual de México
        LocalDateTime fechaCreacion = pedidoDto.getFechaCreacion();
        if (fechaCreacion == null) {
            fechaCreacion = LocalDateTime.now(ZoneId.of("America/Mexico_City"));
        }
        
        return new Pedido(
            pedidoDto.getId(),
            pedidoDto.getIdCliente(),
            pedidoDto.getIdEmpleado(), // ✅ AGREGADO
            fechaCreacion,
            pedidoDto.getEstadoPedido(),
            pedidoDto.getTipoEntrega(),
            pedidoDto.getEnLinea(),
            pedidoDto.getCalle(),
            pedidoDto.getNumeroExterior(),
            pedidoDto.getNumeroInterior(),
            pedidoDto.getColonia(),
            pedidoDto.getCiudad(),
            pedidoDto.getEstadoDireccion(),
            pedidoDto.getCodigoPostal(),
            pedidoDto.getReferenciasEntrega(),
            pedidoDto.getNumeroTelefono()
        );
    }
}
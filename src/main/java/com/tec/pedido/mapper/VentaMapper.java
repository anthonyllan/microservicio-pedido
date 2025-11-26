package com.tec.pedido.mapper;

import com.tec.pedido.dto.VentaDto;
import com.tec.pedido.entity.Venta;

public class VentaMapper {
	
	public static VentaDto mapToVentaDto(Venta venta) {
		if (venta == null) {
			return null;
		} else {
			return new VentaDto(
					venta.getId(),
					PedidoMapper.mapToPedidoDto(venta.getIdPedido()),
					venta.getFechaVenta(),
					venta.getIdEmpleado());
		}
	}
	
	public static Venta mapToVenta(VentaDto ventaDto) {
		if (ventaDto == null) {
			return null;
		} else {
			return new Venta(
					ventaDto.getId(),
					PedidoMapper.mapToPedido(ventaDto.getIdPedido()),
					ventaDto.getFechaVenta(),
					ventaDto.getIdEmpleado());
		}
	}

}

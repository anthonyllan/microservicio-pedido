package com.tec.pedido.mapper;

import com.tec.pedido.dto.PagoDto;
import com.tec.pedido.entity.Pago;
import com.tec.pedido.enums.MetodoPago;

public class PagoMapper {
	
	public static PagoDto mapToPagoDto(Pago pago) {
		if (pago == null) {
			return null;
		} else {
			return new PagoDto(
					pago.getId(),
					PedidoMapper.mapToPedidoDto(pago.getIdPedido()),
					pago.getFechaPago(),
					pago.getMetodoPago(),
					pago.getEstadoPago(),
					pago.getReferenciaPago(),
					pago.getMonto());
		}
	}
	
	public static Pago mapToPago(PagoDto pagoDto) {
		if (pagoDto == null) {
			return null;
		} else {
			return new Pago(
					pagoDto.getId(),
					PedidoMapper.mapToPedido(pagoDto.getIdPedido()),
					pagoDto.getFechaPago(),
					pagoDto.getMetodoPago(),
					pagoDto.getEstadoPago(),
					pagoDto.getReferenciaPago(),
					pagoDto.getMonto());
		}
	}
	
}

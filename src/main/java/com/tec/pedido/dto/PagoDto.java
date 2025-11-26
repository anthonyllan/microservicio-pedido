package com.tec.pedido.dto;

import java.time.LocalDateTime;

import com.tec.pedido.enums.EstadoPago;
import com.tec.pedido.enums.MetodoPago;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PagoDto {

	private Long id;
	private PedidoDto idPedido;
	private LocalDateTime fechaPago;
	private MetodoPago metodoPago;
	private EstadoPago estadoPago;
	private String referenciaPago;
	private Double monto;
}

package com.tec.pedido.dto;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VentaDto {
	
	private Long id;
	private PedidoDto idPedido;
	private Date fechaVenta;
	private Long idEmpleado;

}

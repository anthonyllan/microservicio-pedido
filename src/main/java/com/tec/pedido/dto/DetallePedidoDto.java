package com.tec.pedido.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DetallePedidoDto {
	
	private Long id;
	private PedidoDto idPedido;
	private Long idProducto;
	private int cantidad;
}

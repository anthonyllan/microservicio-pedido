package com.tec.pedido.dto;

import java.time.LocalDateTime;
import com.tec.pedido.enums.EstadoPedido;
import com.tec.pedido.enums.TipoEntrega;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PedidoDto {
	
	private Long id;
	private Long idCliente;
	private Long idEmpleado; // ✅ AGREGADO
	private LocalDateTime fechaCreacion;
	private EstadoPedido estadoPedido;
	private TipoEntrega tipoEntrega;
	private Boolean enLinea;
	private String calle;
	private String numeroExterior;
	private String numeroInterior;
	private String colonia;
	private String ciudad;
	private String estadoDireccion;
	private String codigoPostal;
	private String referenciasEntrega;
	private String numeroTelefono;
}
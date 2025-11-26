package com.tec.pedido.entity;

import java.time.LocalDateTime;
import com.tec.pedido.enums.EstadoPedido;
import com.tec.pedido.enums.TipoEntrega;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "pedido")
public class Pedido {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "idCliente", nullable = false)
	private Long idCliente;
	
	@Column(name = "idEmpleado", nullable = true) // ✅ AGREGADO (nullable porque no todos los pedidos tienen empleado)
	private Long idEmpleado;
	
	@Column(name = "fechaCreacion", nullable = false)
	private LocalDateTime fechaCreacion;
	
	@Column(name = "estadoPedido", nullable = false)
	private EstadoPedido estadoPedido;
	
	@Column(name = "tipoEntrega", nullable = false)
	private TipoEntrega tipoEntrega;
	
	@Column(name = "enLinea", nullable = false)
	private Boolean enLinea;
	
	@Column(name = "calle", nullable = true)
	private String calle;
	
	@Column(name = "numeroExterior", nullable = true)
	private String numeroExterior;
	
	@Column(name = "numeroInterior", nullable = true)
	private String numeroInterior;
	
	@Column(name = "colonia", nullable = true)
	private String colonia;
	
	@Column(name = "ciudad", nullable = false)
	private String ciudad;
	
	@Column(name = "estadoDireccion", nullable = false)
	private String estadoDireccion;
	
	@Column(name = "codigoPostal", nullable = false)
	private String codigoPostal;
	
	@Column(name = "referenciasEntrega", nullable = false)
	private String referenciasEntrega;
	
	@Column(name = "numeroTelefono", nullable = true)
	private String numeroTelefono;
}
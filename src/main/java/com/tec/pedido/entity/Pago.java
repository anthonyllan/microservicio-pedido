package com.tec.pedido.entity;

import java.time.LocalDateTime;

import com.tec.pedido.enums.EstadoPago;
import com.tec.pedido.enums.MetodoPago;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "pago")
public class Pago {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne  
    @JoinColumn(name = "idPedido", nullable = false)
	private Pedido idPedido;
	
	@Column(name = "fechaPago", nullable = false)
	private LocalDateTime fechaPago;
	
	@Column(name = "metodoPago", nullable = false)
	private MetodoPago metodoPago;
	
	@Column(name = "estadoPago", nullable = false)
	private EstadoPago estadoPago;
	
	@Column(name = "referenciaPago", nullable = false)
	private String referenciaPago;
	
	@Column(name = "monto", nullable = false)
	private Double monto;
	
}

package com.tec.pedido.entity;

import java.sql.Date;
import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "venta")
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "idPedido", nullable = false)
    private Pedido idPedido;

    @Column(name = "fechaVenta", nullable = false)
    private Date fechaVenta;

    @Column(name = "idEmpleado", nullable = true)
    private Long idEmpleado;
}
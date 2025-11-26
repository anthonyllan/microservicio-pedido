package com.tec.pedido.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tec.pedido.entity.Venta;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {
	 //buscar por id del empleado
    List<Venta> findByIdEmpleado(Long idEmpleado);
    
    //(para buscar por pedido)
    Optional<Venta> findByIdPedidoId(Long idPedido);
}
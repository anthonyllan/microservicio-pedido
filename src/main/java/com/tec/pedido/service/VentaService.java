package com.tec.pedido.service;

import com.tec.pedido.dto.VentaDto;
import java.util.List;

public interface VentaService {
    VentaDto registrarVenta(VentaDto ventaDto);
    List<VentaDto> obtenerTodasVentas();
    List<VentaDto> obtenerVentasPorEmpleado(Long idEmpleado);
    VentaDto obtenerVentaPorPedido(Long idPedido);
}
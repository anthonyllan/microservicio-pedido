package com.tec.pedido.serviceImpl;

import com.tec.pedido.dto.VentaDto;
import com.tec.pedido.entity.Venta;
import com.tec.pedido.mapper.VentaMapper;
import com.tec.pedido.repository.VentaRepository;
import com.tec.pedido.service.VentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VentaServiceImpl implements VentaService {

    private final VentaRepository ventaRepository;

    @Override
    public VentaDto registrarVenta(VentaDto ventaDto) {
        Venta venta = VentaMapper.mapToVenta(ventaDto);
        Venta guardada = ventaRepository.save(venta);
        return VentaMapper.mapToVentaDto(guardada);
    }

    @Override
    public List<VentaDto> obtenerTodasVentas() {
        return ventaRepository.findAll().stream()
            .map(VentaMapper::mapToVentaDto)
            .collect(Collectors.toList());
    }

    @Override
    public List<VentaDto> obtenerVentasPorEmpleado(Long idEmpleado) {
        // ✅ USAR EL MÉTODO DEL REPOSITORIO (más eficiente)
        return ventaRepository.findByIdEmpleado(idEmpleado).stream()
            .map(VentaMapper::mapToVentaDto)
            .collect(Collectors.toList());
    }

    @Override
    public VentaDto obtenerVentaPorPedido(Long idPedido) {
        // ✅ USAR EL MÉTODO DEL REPOSITORIO (más eficiente)
        return ventaRepository.findByIdPedidoId(idPedido)
            .map(VentaMapper::mapToVentaDto)
            .orElse(null);
    }
}
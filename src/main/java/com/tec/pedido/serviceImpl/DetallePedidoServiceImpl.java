package com.tec.pedido.serviceImpl;

import com.tec.pedido.dto.DetallePedidoDto;
import com.tec.pedido.entity.DetallePedido;
import com.tec.pedido.mapper.DetallePedidoMapper;
import com.tec.pedido.repository.DetallePedidoRepository;
import com.tec.pedido.service.DetallePedidoService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DetallePedidoServiceImpl implements DetallePedidoService {

    private final DetallePedidoRepository detallePedidoRepository;

    @Override
    public DetallePedidoDto registrarDetallePedido(DetallePedidoDto detallePedidoDto) {
        DetallePedido detallePedido = DetallePedidoMapper.mapToPedido(detallePedidoDto);
        DetallePedido guardado = detallePedidoRepository.save(detallePedido);
        return DetallePedidoMapper.mapToPedidoDto(guardado);
    }

    @Override
    public List<DetallePedidoDto> obtenerDetallesPorPedido(Long idPedido) {
        List<DetallePedido> detalles = detallePedidoRepository.findAll()
            .stream()
            .filter(d -> d.getIdPedido().getId().equals(idPedido))
            .collect(Collectors.toList());
        return detalles.stream().map(DetallePedidoMapper::mapToPedidoDto).collect(Collectors.toList());
    }
}
package com.tec.pedido.serviceImpl;

import com.tec.pedido.dto.PagoDto;
import com.tec.pedido.entity.Pago;
import com.tec.pedido.enums.EstadoPago;
import com.tec.pedido.mapper.PagoMapper;
import com.tec.pedido.repository.PagoRepository;
import com.tec.pedido.service.PagoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PagoServiceImpl implements PagoService {

    private final PagoRepository pagoRepository;

    @Override
    public PagoDto registrarPago(PagoDto pagoDto) {
        Pago pago = PagoMapper.mapToPago(pagoDto);
        Pago guardado = pagoRepository.save(pago);
        return PagoMapper.mapToPagoDto(guardado);
    }

    @Override
    public PagoDto obtenerPagoPorId(Long id) {
        Pago pago = pagoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pago no encontrado"));
        return PagoMapper.mapToPagoDto(pago);
    }

    @Override
    public List<PagoDto> obtenerPagosPorPedido(Long idPedido) {
        List<Pago> pagos = pagoRepository.findAll().stream()
                .filter(p -> p.getIdPedido().getId().equals(idPedido))
                .collect(Collectors.toList());
        return pagos.stream().map(PagoMapper::mapToPagoDto).collect(Collectors.toList());
    }

    @Override
    public List<PagoDto> obtenerTodosPagos() {
        return pagoRepository.findAll().stream()
                .map(PagoMapper::mapToPagoDto)
                .collect(Collectors.toList());
    }

    @Override
    public void actualizarEstadoPago(Long idPago, String nuevoEstado) {
        Pago pago = pagoRepository.findById(idPago)
                .orElseThrow(() -> new RuntimeException("Pago no encontrado"));
        pago.setEstadoPago(EstadoPago.valueOf(nuevoEstado));
        pagoRepository.save(pago);
    }
}
package com.tec.pedido.serviceImpl;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.tec.pedido.dto.PedidoDto;
import com.tec.pedido.dto.ProductoDto;
import com.tec.pedido.dto.VentaDto;
import com.tec.pedido.entity.DetallePedido;
import com.tec.pedido.entity.Pedido;
import com.tec.pedido.enums.EstadoPedido;
import com.tec.pedido.exception.ResourceNotFoundException;
import com.tec.pedido.mapper.PedidoMapper;
import com.tec.pedido.repository.DetallePedidoRepository;
import com.tec.pedido.repository.PedidoRepository;
import com.tec.pedido.service.PedidoService;
import com.tec.pedido.service.VentaService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final DetallePedidoRepository detallePedidoRepository;
    private final VentaService ventaService;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${microservicio.producto.url}")
    private String productoServiceUrl;

    @Override
    public PedidoDto registrarPedido(PedidoDto pedidoDto) {
        System.out.println("🇲🇽 Fecha/hora recibida del frontend: " + pedidoDto.getFechaCreacion());
        System.out.println("👤 ID Empleado recibido: " + pedidoDto.getIdEmpleado());

        Pedido pedido = PedidoMapper.mapToPedido(pedidoDto);

        System.out.println("📅 Fecha/hora convertida para BD: " + pedido.getFechaCreacion());

        Pedido pedidoGuardado = pedidoRepository.save(pedido);

        System.out.println("💾 Fecha/hora guardada en BD: " + pedidoGuardado.getFechaCreacion());
        System.out.println("💾 ID Empleado guardado en BD: " + pedidoGuardado.getIdEmpleado());

        Double total = calcularTotalPedido(pedidoGuardado.getId());

        VentaDto ventaDto = new VentaDto();
        ventaDto.setIdPedido(PedidoMapper.mapToPedidoDto(pedidoGuardado));

        LocalDateTime fechaActualMexico = LocalDateTime.now(ZoneId.of("America/Mexico_City"));
        java.sql.Date fechaVenta = java.sql.Date.valueOf(fechaActualMexico.toLocalDate());
        ventaDto.setFechaVenta(fechaVenta);

        ventaDto.setIdEmpleado(pedidoGuardado.getIdEmpleado());

        System.out.println("💰 Registrando venta con fecha: " + fechaVenta);
        System.out.println("💰 Registrando venta con idEmpleado: " + pedidoGuardado.getIdEmpleado());

        ventaService.registrarVenta(ventaDto);

        return PedidoMapper.mapToPedidoDto(pedidoGuardado);
    }

    @Override
    public PedidoDto cambiarEstadoPedido(Long idPedido, String nuevoEstado) {
        Pedido pedido = pedidoRepository.findById(idPedido)
            .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con ID: " + idPedido));

        EstadoPedido estadoActual = pedido.getEstadoPedido();
        EstadoPedido siguiente;
        try {
            siguiente = EstadoPedido.valueOf(nuevoEstado.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Estado inválido: " + nuevoEstado);
        }

        String tipoEntrega = pedido.getTipoEntrega() != null ? pedido.getTipoEntrega().name() : "";

        if ("PICKUP_EN_MOSTRADOR".equalsIgnoreCase(tipoEntrega)) {
            validarTransicionPickUp(estadoActual, siguiente);
        } else if ("PARA_LLEVAR".equalsIgnoreCase(tipoEntrega)) {
            validarTransicionParaLlevar(estadoActual, siguiente);
        } else if ("DOMICILIO".equalsIgnoreCase(tipoEntrega)) {
            validarTransicionDomicilio(estadoActual, siguiente);
        } else {
            throw new IllegalArgumentException("Tipo de entrega desconocido: " + tipoEntrega);
        }

        pedido.setEstadoPedido(siguiente);
        pedidoRepository.save(pedido);
        return PedidoMapper.mapToPedidoDto(pedido);
    }

    private void validarTransicionPickUp(EstadoPedido actual, EstadoPedido siguiente) {
        switch (actual) {
            case REGISTRADO:
                if (siguiente != EstadoPedido.PAGADO && siguiente != EstadoPedido.PREPARANDO) {
                    throw new IllegalArgumentException("Transición no válida de REGISTRADO a " + siguiente);
                }
                break;
            case PAGADO:
                if (siguiente != EstadoPedido.PREPARANDO) {
                    throw new IllegalArgumentException("Transición no válida de PAGADO a " + siguiente);
                }
                break;
            case PREPARANDO:
                if (siguiente != EstadoPedido.LISTO) {
                    throw new IllegalArgumentException("Transición no válida de PREPARANDO a " + siguiente);
                }
                break;
            case LISTO:
                if (siguiente != EstadoPedido.ENTREGADO) {
                    throw new IllegalArgumentException("Transición no válida de LISTO a " + siguiente);
                }
                break;
            case ENTREGADO:
                throw new IllegalArgumentException("El pedido ya fue entregado");
            default:
                throw new IllegalArgumentException("Estado actual no soportado: " + actual);
        }
    }

    private void validarTransicionParaLlevar(EstadoPedido actual, EstadoPedido siguiente) {
        switch (actual) {
            case REGISTRADO:
                if (siguiente != EstadoPedido.PAGADO && siguiente != EstadoPedido.PREPARANDO) {
                    throw new IllegalArgumentException("Transición no válida para PARA_LLEVAR: " + actual + " → " + siguiente);
                }
                break;
            case PAGADO:
                if (siguiente != EstadoPedido.PREPARANDO && siguiente != EstadoPedido.ENTREGADO) {
                    throw new IllegalArgumentException("Transición no válida para PARA_LLEVAR: " + actual + " → " + siguiente);
                }
                break;
            case PREPARANDO:
                if (siguiente != EstadoPedido.LISTO) {
                    throw new IllegalArgumentException("Transición no válida para PARA_LLEVAR: " + actual + " → " + siguiente);
                }
                break;
            case LISTO:
                if (siguiente != EstadoPedido.PAGADO && siguiente != EstadoPedido.ENTREGADO) {
                    throw new IllegalArgumentException("Transición no válida para PARA_LLEVAR: " + actual + " → " + siguiente);
                }
                break;
            case ENTREGADO:
                throw new IllegalArgumentException("El pedido ya fue entregado");
            default:
                throw new IllegalArgumentException("Estado actual no soportado: " + actual);
        }
    }

    private void validarTransicionDomicilio(EstadoPedido actual, EstadoPedido siguiente) {
        switch (actual) {
            case REGISTRADO:
                if (siguiente != EstadoPedido.PAGADO && siguiente != EstadoPedido.PREPARANDO) {
                    throw new IllegalArgumentException("Transición no válida para DOMICILIO: " + actual + " → " + siguiente);
                }
                break;
            case PAGADO:
                if (siguiente != EstadoPedido.PREPARANDO) {
                    throw new IllegalArgumentException("Transición no válida para DOMICILIO: " + actual + " → " + siguiente);
                }
                break;
            case PREPARANDO:
                if (siguiente != EstadoPedido.LISTO) {
                    throw new IllegalArgumentException("Transición no válida para DOMICILIO: " + actual + " → " + siguiente);
                }
                break;
            case LISTO:
                if (siguiente != EstadoPedido.EN_CAMINO && siguiente != EstadoPedido.ENTREGADO) {
                    throw new IllegalArgumentException("Transición no válida para DOMICILIO: " + actual + " → " + siguiente);
                }
                break;
            case EN_CAMINO:
                if (siguiente != EstadoPedido.ENTREGADO) {
                    throw new IllegalArgumentException("Transición no válida para DOMICILIO: " + actual + " → " + siguiente);
                }
                break;
            case ENTREGADO:
                throw new IllegalArgumentException("El pedido ya fue entregado");
            default:
                throw new IllegalArgumentException("Estado actual no soportado: " + actual);
        }
    }

    @Override
    public PedidoDto obtenerPedidoPorId(Long idPedido) {
        Pedido pedido = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
        return PedidoMapper.mapToPedidoDto(pedido);
    }

    @Override
    public List<PedidoDto> obtenerPedidosPorCliente(Long idCliente) {
        List<Pedido> pedidos = pedidoRepository.findAll().stream()
                .filter(p -> p.getIdCliente() != null && p.getIdCliente().equals(idCliente))
                .collect(Collectors.toList());

        System.out.println("🔍 Buscando pedidos del cliente: " + idCliente + " → encontrados: " + pedidos.size());

        return pedidos.stream()
                .map(PedidoMapper::mapToPedidoDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<PedidoDto> obtenerTodosPedidos() {
        return pedidoRepository.findAll().stream()
                .map(PedidoMapper::mapToPedidoDto)
                .collect(Collectors.toList());
    }

    private Double calcularTotalPedido(Long idPedido) {
        List<DetallePedido> detalles = detallePedidoRepository.findAll().stream()
            .filter(d -> d.getIdPedido().getId().equals(idPedido))
            .collect(Collectors.toList());
        Double total = 0.0;
        for (DetallePedido d : detalles) {
            Double precio = getPrecioProducto(d.getIdProducto());
            total += precio * d.getCantidad();
        }
        return total;
    }

    private Double getPrecioProducto(Long idProducto) {
        try {
            String url = productoServiceUrl + "/api/productos/" + idProducto;
            ProductoDto producto = restTemplate.getForObject(url, ProductoDto.class);
            return (producto != null && producto.getPrecio() != null) ? producto.getPrecio() : 0.0;
        } catch (Exception e) {
            System.err.println("Error obteniendo precio del producto " + idProducto + ": " + e.getMessage());
            return 0.0;
        }
    }

    @Override
    public List<PedidoDto> obtenerPedidosLocales() {
        return pedidoRepository.findAll()
            .stream()
            .filter(p -> Boolean.FALSE.equals(p.getEnLinea()))
            .map(PedidoMapper::mapToPedidoDto)
            .collect(Collectors.toList());
    }

    @Override
    public List<PedidoDto> obtenerPedidosEnLinea() {
        return pedidoRepository.findAll()
            .stream()
            .filter(p -> Boolean.TRUE.equals(p.getEnLinea()))
            .map(PedidoMapper::mapToPedidoDto)
            .collect(Collectors.toList());
    }

    @Override
    public List<PedidoDto> obtenerPedidosEnProcesoPorCliente(Long idCliente) {
        return pedidoRepository.findAll().stream()
            .filter(p -> p.getIdCliente() != null && p.getIdCliente().equals(idCliente))
            .filter(p -> p.getEstadoPedido() != EstadoPedido.ENTREGADO)
            .map(PedidoMapper::mapToPedidoDto)
            .collect(Collectors.toList());
    }
}


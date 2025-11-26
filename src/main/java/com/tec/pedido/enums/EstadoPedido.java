package com.tec.pedido.enums;

public enum EstadoPedido {
    REGISTRADO,
    PAGADO,
    PREPARANDO,
    LISTO,
    EN_CAMINO,     // 🆕 Nuevo estado para entregas a domicilio
    ENTREGADO,
    CANCELADO
}
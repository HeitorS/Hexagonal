package com.app.pedidos.application.port.in;

import com.app.pedidos.domain.Pedido;

import java.util.Optional;

public interface ConsultarPedidoUseCase {
    Optional<Pedido> consultarPorId(String id);
}

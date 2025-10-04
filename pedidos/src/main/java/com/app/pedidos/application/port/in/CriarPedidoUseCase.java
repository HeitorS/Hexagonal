package com.app.pedidos.application.port.in;

import com.app.pedidos.domain.Pedido;

import java.util.Optional;

public interface CriarPedidoUseCase {
    Pedido criar(Pedido pedido);

    Optional<Pedido> consultarPorId(String id);
}

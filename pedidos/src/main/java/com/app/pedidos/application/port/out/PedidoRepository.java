package com.app.pedidos.application.port.out;

import com.app.pedidos.domain.Pedido;

import java.util.Optional;

public interface PedidoRepository {
    Pedido salvar(Pedido pedido);
    Optional<Pedido> buscarPorId(String id);
}

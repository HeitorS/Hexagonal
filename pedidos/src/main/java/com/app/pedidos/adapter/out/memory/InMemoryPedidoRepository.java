package com.app.pedidos.adapter.out.memory;

import com.app.pedidos.application.port.out.PedidoRepository;
import com.app.pedidos.domain.Pedido;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryPedidoRepository implements PedidoRepository {

    private final Map<String, Pedido> db = new ConcurrentHashMap<>();

    @Override
    public Pedido salvar(Pedido pedido) {
        db.put(pedido.getId(), pedido);
        return pedido;
    }

    @Override
    public Optional<Pedido> buscarPorId(String id) {
        return Optional.empty();
    }
}
package com.app.pedidos.application.service;

import com.app.pedidos.application.port.in.ConsultarPedidoUseCase;
import com.app.pedidos.application.port.in.CriarPedidoUseCase;
import com.app.pedidos.application.port.out.PedidoRepository;
import com.app.pedidos.domain.Pedido;

import java.math.BigDecimal;
import java.util.Optional;

public class PedidoService implements CriarPedidoUseCase, ConsultarPedidoUseCase {
    private final PedidoRepository repo;
    public PedidoService(PedidoRepository repo) { this.repo = repo; }

    @Override
    public Pedido criar(Pedido pedido) {
        BigDecimal total = pedido.getItens().stream()
                .map(i -> i.getPrecoUnitario().multiply(BigDecimal.valueOf(i.getQuantidade())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        pedido.setTotal(total);
        return repo.salvar(pedido); // chama Port de saída
    }

    @Override
    public Optional<Pedido> consultarPorId(String id) {
        return repo.buscarPorId(id);
    }
}
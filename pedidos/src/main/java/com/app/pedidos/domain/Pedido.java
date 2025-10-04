package com.app.pedidos.domain;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public class Pedido {
    private final String id;
    private final List<ItemPedido> itens;
    private BigDecimal total = BigDecimal.ZERO;

    public Pedido(String id, List<ItemPedido> itens) {
        this.id = Objects.requireNonNull(id, "id é obrigatório");
        this.itens = List.copyOf(Objects.requireNonNull(itens, "itens é obrigatório"));
        recalcularTotal();
    }

    public String getId() { return id; }
    public List<ItemPedido> getItens() { return itens; }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public void recalcularTotal() {
        this.total = itens.stream()
                .map(i -> i.getPrecoUnitario().multiply(BigDecimal.valueOf(i.getQuantidade())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}

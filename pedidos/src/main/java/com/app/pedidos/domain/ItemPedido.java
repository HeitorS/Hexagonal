package com.app.pedidos.domain;

import java.math.BigDecimal;
import java.util.Objects;

public class ItemPedido {
    private final String sku;
    private final int quantidade;
    private final BigDecimal precoUnitario;

    public ItemPedido(String sku, int quantidade, BigDecimal precoUnitario) {
        this.sku = Objects.requireNonNull(sku, "sku é obrigatório");
        if (quantidade <= 0) throw new IllegalArgumentException("quantidade deve ser > 0");
        this.quantidade = quantidade;
        this.precoUnitario = Objects.requireNonNull(precoUnitario, "precoUnitario é obrigatório");
    }

    public String getSku() { return sku; }
    public int getQuantidade() { return quantidade; }
    public BigDecimal getPrecoUnitario() { return precoUnitario; }
}

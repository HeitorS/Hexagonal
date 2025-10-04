package com.app.pedidos.adapter.in.web.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.math.BigDecimal;

public class PedidoRequest {

    @NotNull
    private String id;

    @NotEmpty
    private List<ItemRequest> itens;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public List<ItemRequest> getItens() { return itens; }
    public void setItens(List<ItemRequest> itens) { this.itens = itens; }

    public static class ItemRequest {
        @NotNull
        private String sku;

        @NotNull
        private Integer quantidade;

        @NotNull
        private BigDecimal precoUnitario;

        public String getSku() { return sku; }
        public void setSku(String sku) { this.sku = sku; }

        public Integer getQuantidade() { return quantidade; }
        public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

        public BigDecimal getPrecoUnitario() { return precoUnitario; }
        public void setPrecoUnitario(BigDecimal precoUnitario) { this.precoUnitario = precoUnitario; }
    }
}
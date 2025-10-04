package com.app.pedidos.adapter.in.web.dto;

import java.math.BigDecimal;
import java.util.List;

public class PedidoResponse {
    private String id;
    private List<ItemResponse> itens;
    private BigDecimal total;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public List<ItemResponse> getItens() { return itens; }
    public void setItens(List<ItemResponse> itens) { this.itens = itens; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public static class ItemResponse {
        private String sku;
        private Integer quantidade;
        private BigDecimal precoUnitario;

        public String getSku() { return sku; }
        public void setSku(String sku) { this.sku = sku; }

        public Integer getQuantidade() { return quantidade; }
        public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

        public BigDecimal getPrecoUnitario() { return precoUnitario; }
        public void setPrecoUnitario(BigDecimal precoUnitario) { this.precoUnitario = precoUnitario; }
    }
}

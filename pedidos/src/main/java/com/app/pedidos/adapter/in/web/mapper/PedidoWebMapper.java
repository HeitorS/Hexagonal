package com.app.pedidos.adapter.in.web.mapper;

import com.app.pedidos.adapter.in.web.dto.PedidoRequest;
import com.app.pedidos.adapter.in.web.dto.PedidoResponse;
import com.app.pedidos.domain.ItemPedido;
import com.app.pedidos.domain.Pedido;

import java.util.stream.Collectors;

public class PedidoWebMapper {

    public static Pedido toDomain(PedidoRequest req) {
        var itens = req.getItens().stream()
                .map(i -> new ItemPedido(i.getSku(), i.getQuantidade(), i.getPrecoUnitario()))
                .collect(Collectors.toList());
        return new Pedido(req.getId(), itens);
    }

    public static PedidoResponse toResponse(Pedido pedido) {
        var resp = new PedidoResponse();
        resp.setId(pedido.getId());
        resp.setTotal(pedido.getTotal());
        var itens = pedido.getItens().stream().map(i -> {
            var ir = new PedidoResponse.ItemResponse();
            ir.setSku(i.getSku());
            ir.setQuantidade(i.getQuantidade());
            ir.setPrecoUnitario(i.getPrecoUnitario());
            return ir;
        }).collect(Collectors.toList());
        resp.setItens(itens);
        return resp;
    }
}
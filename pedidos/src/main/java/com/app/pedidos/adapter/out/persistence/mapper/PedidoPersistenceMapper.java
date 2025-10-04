package com.app.pedidos.adapter.out.persistence.mapper;

import com.app.pedidos.adapter.out.persistence.entity.ItemPedidoEntity;
import com.app.pedidos.adapter.out.persistence.entity.PedidoEntity;
import com.app.pedidos.domain.ItemPedido;
import com.app.pedidos.domain.Pedido;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class PedidoPersistenceMapper {

    public PedidoEntity toEntity(Pedido pedido) {
        var pe = new PedidoEntity();
        pe.setId(pedido.getId());
        pe.setTotal(pedido.getTotal());

        var itens = pedido.getItens().stream().map(i -> {
            var ie = new ItemPedidoEntity();
            ie.setPedido(pe);
            ie.setSku(i.getSku());
            ie.setQuantidade(i.getQuantidade());
            ie.setPrecoUnitario(i.getPrecoUnitario());
            return ie;
        }).collect(Collectors.toList());

        pe.setItens(itens);
        return pe;
    }

    public Pedido toDomain(PedidoEntity pe) {
        var itens = pe.getItens().stream().map(ie ->
                new ItemPedido(ie.getSku(), ie.getQuantidade(), ie.getPrecoUnitario())
        ).collect(Collectors.toList());

        var p = new Pedido(pe.getId(), itens);
        p.setTotal(pe.getTotal());
        return p;
    }
}

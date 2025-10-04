package com.app.pedidos.adapter.out.persistence;

import com.app.pedidos.adapter.out.persistence.mapper.PedidoPersistenceMapper;
import com.app.pedidos.adapter.out.persistence.spring.PedidoJpaRepository;
import com.app.pedidos.application.port.out.PedidoRepository;
import com.app.pedidos.domain.Pedido;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class PedidoRepositoryJpaAdapter implements PedidoRepository {
    private final PedidoJpaRepository jpa;
    private final PedidoPersistenceMapper mapper;

    public PedidoRepositoryJpaAdapter(PedidoJpaRepository jpa, PedidoPersistenceMapper mapper) {
        this.jpa = jpa;
        this.mapper = mapper;
    }

    @Override
    public Pedido salvar(Pedido pedido) {
        var entity = mapper.toEntity(pedido);
        var saved  = jpa.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Pedido> buscarPorId(String id) {
        return jpa.findById(id).map(mapper::toDomain);
    }
}

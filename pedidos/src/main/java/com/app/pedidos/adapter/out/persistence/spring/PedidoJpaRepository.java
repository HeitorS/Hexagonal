package com.app.pedidos.adapter.out.persistence.spring;

import com.app.pedidos.adapter.out.persistence.entity.PedidoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoJpaRepository extends JpaRepository<PedidoEntity, String> {}

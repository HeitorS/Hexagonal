package com.app.pedidos.config;

import com.app.pedidos.application.port.out.PedidoRepository;
import com.app.pedidos.application.service.PedidoService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public PedidoService pedidoService(PedidoRepository repo) {
        return new PedidoService(repo);
    }



}

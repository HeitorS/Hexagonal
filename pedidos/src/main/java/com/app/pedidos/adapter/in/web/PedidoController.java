package com.app.pedidos.adapter.in.web;

import com.app.pedidos.adapter.in.web.dto.PedidoRequest;
import com.app.pedidos.adapter.in.web.dto.PedidoResponse;
import com.app.pedidos.adapter.in.web.mapper.PedidoWebMapper;
import com.app.pedidos.application.port.in.ConsultarPedidoUseCase;
import com.app.pedidos.application.port.in.CriarPedidoUseCase;
import com.app.pedidos.domain.Pedido;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final CriarPedidoUseCase criarPedidoUseCase;
    private final ConsultarPedidoUseCase consultarPedidoUseCase;

    public PedidoController(CriarPedidoUseCase criarPedidoUseCase, ConsultarPedidoUseCase consultarPedidoUseCase) {
        this.criarPedidoUseCase = criarPedidoUseCase;
        this.consultarPedidoUseCase = consultarPedidoUseCase;
    }

    @PostMapping
    public ResponseEntity<PedidoResponse> criar(@Valid @RequestBody PedidoRequest req) {
        Pedido pedido = PedidoWebMapper.toDomain(req);
        Pedido salvo = criarPedidoUseCase.criar(pedido);
        return ResponseEntity.ok(PedidoWebMapper.toResponse(salvo));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponse> consultar(@PathVariable String id) {
        return consultarPedidoUseCase.consultarPorId(id)
                .map(p -> ResponseEntity.ok(PedidoWebMapper.toResponse(p)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}

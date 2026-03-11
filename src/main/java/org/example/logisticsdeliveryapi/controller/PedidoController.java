package org.example.logisticsdeliveryapi.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/pedidos")

public class PedidoController {

    @Autowired
    private PedidoRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity cadastrar(@RequestBody @Valid DadosCadastroPedido dados, UriComponentsBuilder uriBuilder)
        var pedido = new Pedido();

    pedido.setClienteNome(dados.clienteNome());
    pedido.setEnderecoEntrega(dados.enderecoEntrega());
    pedido.setValorTotal(dados.valorTotal());
    pedido.setStatus(StatusPedido.PENDENTE);


    repository.save(pedido)

    var uri = uriBuilder.path("/pedidos/{id}").buildAndExpand(pedido.getId()).toUri();
        return ResponseEntity.created(uri).body(pedido); // Por enquanto devolvemos a entity para testar
}



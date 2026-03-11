package org.example.logisticsdeliveryapi.domain.pedido;


public record DadosDetalhamentoPedido(Long id, String enderecoEntrega, StatusPedido status) {
    public DadosDetalhamentoPedido(Pedido pedido) {
        this(pedido.getId(), pedido.getEnderecoEntrega(), pedido.getStatus());
    }
}
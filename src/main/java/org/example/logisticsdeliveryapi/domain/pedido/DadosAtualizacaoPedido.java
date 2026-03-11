package org.example.logisticsdeliveryapi.domain.pedido;

import jakarta.validation.constraints.NotNull;

public record DadosAtualizacaoPedido(
        @NotNull
        Long id,
        String novoEndereco
) {
}
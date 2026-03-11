package org.example.logisticsdeliveryapi.domain.pedido;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record DadosCadastroPedido(
        @NotBlank String clienteNome,
        @NotBlank String enderecoEntrega,
        @NotNull BigDecimal valorTotal
) {}
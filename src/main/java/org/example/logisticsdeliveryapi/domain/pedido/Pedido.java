package org.example.logisticsdeliveryapi.domain.pedido;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pedidos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")

public class Pedido {
    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)

    private long id;

    private String clienteNome;
    private String enderecoEntrega;
    private BigDecimal valorTotal;

    @Enumerated(EnumType.STRING)
    private  StatusPedido status;

    @CreationTimestamp
    private LocalDateTime dataCriacao;

    public Pedido(DadosCadastroPedido dados) {
        this.clienteNome = dados.clienteNome();
        this.enderecoEntrega = dados.enderecoEntrega();
        this.valorTotal = dados.valorTotal();
        this.status = StatusPedido.PENDENTE;
    }

}

package org.example.logisticsdeliveryapi.repository;

import org.example.logisticsdeliveryapi.domain.pedido.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}

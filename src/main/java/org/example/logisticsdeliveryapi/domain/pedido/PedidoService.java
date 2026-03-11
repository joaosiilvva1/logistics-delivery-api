package org.example.logisticsdeliveryapi.domain.pedido;

import org.example.logisticsdeliveryapi.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository repository;

    public Pedido cadastrar(DadosCadastroPedido dados) {
        var pedido = new Pedido(dados);
        return repository.save(pedido);
    }

    public Page<DadosDetalhamentoPedido> listar(Pageable paginacao) {
        return repository.findAll(paginacao).map(DadosDetalhamentoPedido::new);
    }

    public Pedido detalhar(Long id) {
        return repository.getReferenceById(id);
    }

    public void cancelarPedido(Long id) {
        var pedido = repository.getReferenceById(id);
        // Regra de negócio: opcionalmente validar status antes de cancelar
        pedido.setStatus(StatusPedido.CANCELADO);
    }
}
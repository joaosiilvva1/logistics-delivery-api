import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.example.logisticsdeliveryapi.domain.pedido.DadosCadastroPedido;
import org.example.logisticsdeliveryapi.domain.pedido.DadosDetalhamentoPedido;
import org.example.logisticsdeliveryapi.domain.pedido.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.data.domain.Pageable;



@RestController
@RequestMapping("pedidos")
public class PedidoController {

    @Autowired
    private PedidoService service; // Agora usamos apenas o Service

    @PostMapping
    @Transactional
    public ResponseEntity cadastrar(@RequestBody @Valid DadosCadastroPedido dados, UriComponentsBuilder uriBuilder) {
        var pedido = service.cadastrar(dados); // Chama o Service
        var uri = uriBuilder.path("/pedidos/{id}").buildAndExpand(pedido.getId()).toUri();
        return ResponseEntity.created(uri).body(new DadosDetalhamentoPedido(pedido));
    }

    @GetMapping
    public ResponseEntity<Page<DadosDetalhamentoPedido>> listar(@PageableDefault(size = 10, sort = {"id"}) Pageable paginacao) {
        var page = service.listar(paginacao); // O Service retorna a página
        return ResponseEntity.ok(page);
    }

}
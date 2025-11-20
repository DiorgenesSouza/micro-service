package io.github.icompras.pedidos.controller;

import io.github.icompras.pedidos.controller.dto.AdicaoNovoPagamentoDTO;
import io.github.icompras.pedidos.controller.mappers.PedidoMapper;
import io.github.icompras.pedidos.model.ErroResposta;
import io.github.icompras.pedidos.model.exception.ItemNaoEncontradoException;
import io.github.icompras.pedidos.model.exception.ValidationException;
import io.github.icompras.pedidos.publisher.DetalhesPedidoMapper;
import io.github.icompras.pedidos.publisher.representation.DetalhePedidoRepresentation;
import io.github.icompras.pedidos.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.github.icompras.pedidos.controller.dto.NovoPedidoDTO;
@RestController
@RequestMapping("pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService service;
    private final PedidoMapper mapper;
    private final DetalhesPedidoMapper detalhesPedidoMapper;

@PostMapping
public ResponseEntity<Object> criar(@RequestBody NovoPedidoDTO dto){
   /* try {
        var pedido = mapper.map(dto);
        var novoPedido = service.criarPedido(pedido);
        return ResponseEntity.ok(novoPedido.getCodigo());
    }catch (ValidationException e){
        var erro = new ErroResposta("Erro validação", e.getField(), e.getMessage());
        return ResponseEntity.badRequest().body(erro);
    }*/
    try {
        var pedido = mapper.map(dto);
        var novoPedido = service.criarPedido(pedido);
        return ResponseEntity.ok(novoPedido.getCodigo());
    } catch (ValidationException e) {
        var erro = new ErroResposta("Erro de validação", e.getField(), e.getMessage());
        return ResponseEntity.badRequest().body(erro);
    } catch (DataIntegrityViolationException e) {
        var erro = new ErroResposta("Erro de banco de dados", null, e.getMostSpecificCause().getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(erro);
    } catch (Exception e) {
        var erro = new ErroResposta("Erro inesperado", null, e.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erro);
    }
}

    @PostMapping("pagamentos")
    public ResponseEntity<Object> adicionarNovoPagamento(
            @RequestBody AdicaoNovoPagamentoDTO dto){
    try {
        service.adicionarNovoPagamento(dto.codigoPedido(), dto.dados(), dto.tipoPagamento());
        return ResponseEntity.noContent().build();
    } catch (ItemNaoEncontradoException e){
        var erro = new ErroResposta(
                "Item não encontrado", "codigoPedido", e.getMessage());
        return ResponseEntity.badRequest().body(erro);
    }

    }

    @GetMapping("{codigo}")
    public ResponseEntity<DetalhePedidoRepresentation> obterDetalhesPedido(
            @PathVariable("codigo") Long codigo){
    return service
            .carregarDadosCompletosPedido(codigo)
            .map(detalhesPedidoMapper::map)
            .map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.notFound().build());

    }


}

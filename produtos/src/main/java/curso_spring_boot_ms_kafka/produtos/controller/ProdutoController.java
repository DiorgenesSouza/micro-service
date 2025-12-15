package curso_spring_boot_ms_kafka.produtos.controller;

import curso_spring_boot_ms_kafka.produtos.model.Produto;
import curso_spring_boot_ms_kafka.produtos.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@RestController
@RequestMapping("produtos")
@RequiredArgsConstructor
public class ProdutoController {

    @Autowired
    private final ProdutoService service;

    @PostMapping
    public ResponseEntity<Produto> salvar(@RequestBody Produto produto) {
        Produto salvo = service.salvar(produto);
        return ResponseEntity.ok(salvo);
    }

//    @GetMapping("{codigo}")
//    public ResponseEntity<Produto> obterDados(@PathVariable("codigo") Long codigo){
//       return service
//               .obterPorCodigo(codigo)
//               .map(ResponseEntity::ok)
//               .orElseGet(() -> ResponseEntity.notFound().build());
//    }
@GetMapping("{codigo}")
public ResponseEntity<Produto> obterDados(@PathVariable("codigo") Long codigo) {

    // 1. Buscar o produto no serviço
    Optional<Produto> optionalProduto = service.obterPorCodigo(codigo);

    // 2. Ponto perfeito para debug/log
    System.out.println("Resultado da busca por código " + codigo + ": " + optionalProduto);

    // 3. Se não encontrar → retorna 404
    if (optionalProduto.isEmpty()) {
        return ResponseEntity.notFound().build();
    }

    // 4. Se encontrou → retorna 200 com o produto
    Produto produto = optionalProduto.get();
    return ResponseEntity.ok(produto);
}

    @DeleteMapping("{codigo}")
    public ResponseEntity<Void> deletar(@PathVariable("codigo") Long codigo){
        var produto = service.obterPorCodigo(codigo)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Produto inexistente"
                ));

        service.deletar(produto);
        return ResponseEntity.noContent().build();
    }
}

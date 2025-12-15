package io.github.cursodsousa.icompras.clientes.controller;

import io.github.cursodsousa.icompras.clientes.model.Cliente;
import io.github.cursodsousa.icompras.clientes.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@RestController
@RequestMapping("clientes")
@RequiredArgsConstructor
public class ClienteController {

    public final ClienteService service;

    @PostMapping
    public ResponseEntity<Cliente> salvar(@RequestBody Cliente cliente){
        service.salvar(cliente);
        return ResponseEntity.ok(cliente);
    }

//    @GetMapping("{codigo}")
//    public ResponseEntity<Cliente> obterDados(@PathVariable("codigo") Long codigo) {
//        return  service
//                .obterPorCodigo(codigo)
//                .map(ResponseEntity::ok)
//                .orElseGet(() -> ResponseEntity.notFound().build());
//    }

    @GetMapping("{codigo}")
    public ResponseEntity<Cliente> obterDados(@PathVariable("codigo") Long codigo) {

        // 1. Buscar no serviço
        Optional<Cliente> optionalCliente = service.obterPorCodigo(codigo);

        // 2. Log ou debug aqui
        System.out.println("Resultado da busca: " + optionalCliente);

        // 3. Se vier vazio → 404
        if (optionalCliente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        // 4. Se encontrou → retorna 200 com o body
        Cliente cliente = optionalCliente.get();
        return ResponseEntity.ok(cliente);
    }

    @DeleteMapping("{codigo}")
    public ResponseEntity<Void> deletar(@PathVariable("codigo") Long codigo){
        var cliente = service.obterPorCodigo(codigo)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "cliente inexistente"
                ));

        service.deletar(cliente);
        return ResponseEntity.noContent().build();
    }
}

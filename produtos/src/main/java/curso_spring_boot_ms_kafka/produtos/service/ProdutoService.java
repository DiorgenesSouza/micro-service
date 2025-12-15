package curso_spring_boot_ms_kafka.produtos.service;

import curso_spring_boot_ms_kafka.produtos.model.Produto;
import curso_spring_boot_ms_kafka.produtos.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository repository;

    public Produto salvar(Produto produto) {

        return repository.save(produto);
    }

    public Optional<Produto> obterPorCodigo(Long codigo) {

        return repository.findById(codigo);
    }

    public void deletar(Produto produto) {
        produto.setAtivo(false);
        repository.save(produto);
    }
}


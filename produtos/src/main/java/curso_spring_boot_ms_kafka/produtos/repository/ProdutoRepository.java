package curso_spring_boot_ms_kafka.produtos.repository;

import curso_spring_boot_ms_kafka.produtos.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}

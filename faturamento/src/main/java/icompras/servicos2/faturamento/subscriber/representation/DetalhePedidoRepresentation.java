package icompras.servicos2.faturamento.subscriber.representation;

import java.math.BigDecimal;
import java.util.List;

public record DetalhePedidoRepresentation(
        Long codigoProduto,
        Long codigoCliente,
        Long codigo,
        Integer quantidade,
        String nome,
        String cpf,
        String logradouro,
        String numero,
        String bairro,
        String email,
        String telefone,
        String dataPedido,
        BigDecimal total,
        BigDecimal valorUnitario,

        List<DetalheItemPedidoRepresentation> itens
) {
}

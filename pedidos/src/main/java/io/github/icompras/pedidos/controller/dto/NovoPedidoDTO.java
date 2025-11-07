package io.github.icompras.pedidos.controller.dto;

import java.util.List;

public record NovoPedidoDTO(
        Long codigoCliente,
        DadosPagamentosDTO dadosPagamento,
        List<ItemPedidoDTO> itens) {
}

package io.github.icompras.pedidos.controller.dto;

public record RecebimentoCallbackPagamentoDTO(
        Long codigo,  String ChavePagamento,
        boolean status, String observacoes) {
}

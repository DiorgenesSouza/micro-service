package icompras.servicos2.faturamento.publisher.representation;

public record AtualizacaoStatusPedido(
        Long codigo, StatusPedido status, String urlNotaFiscal) {
}

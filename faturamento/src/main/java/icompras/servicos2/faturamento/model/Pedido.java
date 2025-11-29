package icompras.servicos2.faturamento.model;

import org.springframework.web.client.HttpClientErrorException;

import java.math.BigDecimal;
import java.util.List;

public record Pedido(Long codigo, Cliente cliente,
                     String data, BigDecimal total, List<ItemPedido> itens) {
}

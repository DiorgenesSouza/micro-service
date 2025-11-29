package icompras.servicos2.faturamento.subscriber;


import com.fasterxml.jackson.databind.ObjectMapper;
import icompras.servicos2.faturamento.GeradorNotaFiscalService;
import icompras.servicos2.faturamento.mapper.PedidoMapper;
import icompras.servicos2.faturamento.model.Pedido;
import icompras.servicos2.faturamento.subscriber.representation.DetalheItemPedidoRepresentation;
import icompras.servicos2.faturamento.subscriber.representation.DetalhePedidoRepresentation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@RequiredArgsConstructor
@Component
public class PedidosPagosSubscriber {

    private final ObjectMapper mapper;
    private final GeradorNotaFiscalService service;
    private final PedidoMapper pedidoMapper;

    @KafkaListener(groupId = "icompras-faturamento",
            topics = "${icompras.kafka.topics.pedidos-pagos}")
    public void listen(String json){
        try {
             log.info("Recebendo pedidos para faturamento: {}", json);
             var representation = mapper.readValue(json, DetalhePedidoRepresentation.class);
            Pedido pedido = pedidoMapper.map(representation);
            service.gerar(pedido);
        }catch (Exception e){
            log.error("Erro na consumação do topico de pedidos pagos:  {} ", e.getMessage());

        }

    }
}

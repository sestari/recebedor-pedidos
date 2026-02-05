package br.com.gerenciadorpedidos.recebedor.publisher;

import br.com.gerenciadorpedidos.recebedor.event.PedidoRecebidoEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PedidoEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange.pedidos}")
    private String exchange;

    @Value("${rabbitmq.routing-key.pedido-recebido}")
    private String routingKeyPedidoRecebido;

    public void publicar(PedidoRecebidoEvent event) {
        log.info("Publicando  idExterno={}", event.getIdExterno());

        rabbitTemplate.convertAndSend(exchange, routingKeyPedidoRecebido, event);

        log.info("Evento publicado com sucesso: idExterno={}", event.getIdExterno());
    }
}

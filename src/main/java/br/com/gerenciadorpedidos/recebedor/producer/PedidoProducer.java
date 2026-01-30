package br.com.gerenciadorpedidos.recebedor.producer;

import br.com.gerenciadorpedidos.recebedor.dto.PedidoMensagem;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PedidoProducer {

    private final RabbitTemplate rabbitTemplate;

    private final Queue filaPedidos;

    public void enviar(PedidoMensagem mensagem) {
        log.info("Enviando pedido para fila: {}", mensagem.getIdExterno());
        rabbitTemplate.convertAndSend(filaPedidos.getName(), mensagem);
        log.info("Pedido enviado com sucesso: {}", mensagem.getIdExterno());
    }
}

package br.com.gerenciadorpedidos.recebedor.service;

import br.com.gerenciadorpedidos.recebedor.dto.PedidoRecebidoResponse;
import br.com.gerenciadorpedidos.recebedor.dto.PedidoRequest;
import br.com.gerenciadorpedidos.recebedor.event.PedidoRecebidoEvent;
import br.com.gerenciadorpedidos.recebedor.publisher.PedidoEventPublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class RecebimentoPedidoService {

    private final PedidoEventPublisher eventPublisher;

    public PedidoRecebidoResponse receber(final PedidoRequest request) {
        log.info("Recebendo pedido: {}", request.getIdExterno());

        final LocalDateTime dataRecebimento = LocalDateTime.now();
        final PedidoRecebidoEvent event = criarEvento(request, dataRecebimento);

        eventPublisher.publicar(event);


        return PedidoRecebidoResponse.builder()
                .idExterno(request.getIdExterno())
                .mensagem("Pedido recebido com sucesso")
                .dataRecebimento(dataRecebimento)
                .build();
    }

    private PedidoRecebidoEvent criarEvento(final PedidoRequest request, final LocalDateTime dataRecebimento) {
        var itens = request.getItens().stream()
                .map(item -> PedidoRecebidoEvent.ItemEvent.builder()
                        .idProduto(item.getIdProduto())
                        .nomeProduto(item.getNomeProduto())
                        .quantidade(item.getQuantidade())
                        .valorUnitario(item.getValorUnitario())
                        .build())
                .toList();

        return PedidoRecebidoEvent.criar(request.getIdExterno(), dataRecebimento, itens);
    }
}

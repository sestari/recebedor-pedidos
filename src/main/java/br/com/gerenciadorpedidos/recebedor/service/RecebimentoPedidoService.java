package br.com.gerenciadorpedidos.recebedor.service;

import br.com.gerenciadorpedidos.recebedor.dto.PedidoMensagem;
import br.com.gerenciadorpedidos.recebedor.dto.PedidoRecebidoResponse;
import br.com.gerenciadorpedidos.recebedor.dto.PedidoRequest;
import br.com.gerenciadorpedidos.recebedor.producer.PedidoProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class RecebimentoPedidoService {

    private final PedidoProducer pedidoProducer;

    public PedidoRecebidoResponse receber(final PedidoRequest request) {
        log.info("Recebendo pedido: {}", request.getIdExterno());

        final LocalDateTime dataRecebimento = LocalDateTime.now();
        final PedidoMensagem mensagem = criarMensagem(request, dataRecebimento);

        pedidoProducer.enviar(mensagem);

        log.info("Pedido recebido e enviado para processamento: {}", request.getIdExterno());

        return PedidoRecebidoResponse.builder()
                .idExterno(request.getIdExterno())
                .mensagem("Pedido recebido com sucesso")
                .dataRecebimento(dataRecebimento)
                .build();
    }

    private PedidoMensagem criarMensagem(final PedidoRequest request, final LocalDateTime dataRecebimento) {
        var itens = request.getItens().stream()
                .map(item -> PedidoMensagem.ItemMensagem.builder()
                        .idProduto(item.getIdProduto())
                        .nomeProduto(item.getNomeProduto())
                        .quantidade(item.getQuantidade())
                        .valorUnitario(item.getValorUnitario())
                        .build())
                .toList();

        return PedidoMensagem.builder()
                .idExterno(request.getIdExterno())
                .dataRecebimento(dataRecebimento)
                .itens(itens)
                .build();
    }
}

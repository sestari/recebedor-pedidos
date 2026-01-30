package br.com.gerenciadorpedidos.recebedor.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PedidoRecebidoResponse {

    private String idExterno;
    private String mensagem;
    private LocalDateTime dataRecebimento;
}

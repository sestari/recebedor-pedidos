package br.com.gerenciadorpedidos.recebedor.controller;

import br.com.gerenciadorpedidos.recebedor.dto.PedidoRecebidoResponse;
import br.com.gerenciadorpedidos.recebedor.dto.PedidoRequest;
import br.com.gerenciadorpedidos.recebedor.service.RecebimentoPedidoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final RecebimentoPedidoService recebimentoPedidoService;

    @PostMapping
    public ResponseEntity<PedidoRecebidoResponse> receber(@Valid @RequestBody PedidoRequest request) {
        PedidoRecebidoResponse response = recebimentoPedidoService.receber(request);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }
}

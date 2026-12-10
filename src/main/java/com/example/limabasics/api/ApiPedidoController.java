package com.example.limabasics.api;

import com.example.limabasics.dto.PedidoDTO;
import com.example.limabasics.entities.Pedido;
import com.example.limabasics.services.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/pedidos")
public class ApiPedidoController {

    private final PedidoService pedidoService;

    public ApiPedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping("/validar")
    public ResponseEntity<?> validarPedido(@Valid @RequestBody PedidoDTO pedidoDto) {
        Pedido guardado = pedidoService.registrarDesdeDto(pedidoDto);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "PedidoDTO validado y registrado correctamente");
        response.put("pedidoId", guardado.getId());
        response.put("pedido", pedidoDto);
        return ResponseEntity.ok(response);
    }
}
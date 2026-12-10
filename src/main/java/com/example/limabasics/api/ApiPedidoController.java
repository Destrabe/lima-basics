package com.example.limabasics.api;

import com.example.limabasics.dto.PedidoDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/pedidos")
public class ApiPedidoController {

    @PostMapping("/validar")
    public ResponseEntity<?> validarPedido(@Valid @RequestBody PedidoDTO pedidoDto) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "PedidoDTO validado correctamente");
        response.put("pedido", pedidoDto);
        return ResponseEntity.ok(response);
    }
}
package com.example.limabasics.services;

import com.example.limabasics.dto.PedidoDTO;
import com.example.limabasics.entities.Pedido;

public interface PedidoService {

    Pedido registrarDesdeDto(PedidoDTO pedidoDto);
}
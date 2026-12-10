package com.example.limabasics.services;

import com.example.limabasics.dto.PedidoDTO;
import com.example.limabasics.entities.Pedido;
import com.example.limabasics.entities.Usuario;
import com.example.limabasics.repositories.PedidoRepository;
import com.example.limabasics.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final UsuarioRepository usuarioRepository;

    public PedidoServiceImpl(PedidoRepository pedidoRepository, UsuarioRepository usuarioRepository) {
        this.pedidoRepository = pedidoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public Pedido registrarDesdeDto(PedidoDTO pedidoDto) {
        Pedido pedido = new Pedido();
        pedido.setTotal(pedidoDto.getTotal());
        pedido.setEstado(pedidoDto.getEstado() != null && !pedidoDto.getEstado().isBlank()
                ? pedidoDto.getEstado()
                : "Confirmado");
        pedido.setFechaCreacion(pedidoDto.getFechaCreacion() != null
                ? pedidoDto.getFechaCreacion()
                : LocalDateTime.now());
        pedido.setTipoDocumento(pedidoDto.getTipoDocumento());
        pedido.setNumeroDocumento(pedidoDto.getNumeroDocumento());
        pedido.setNombres(pedidoDto.getNombres());
        pedido.setApellidos(pedidoDto.getApellidos());
        pedido.setCorreo(pedidoDto.getCorreo());
        pedido.setCelular(pedidoDto.getCelular());
        pedido.setDireccion(pedidoDto.getDireccion());
        pedido.setDistrito(pedidoDto.getDistrito());
        pedido.setReferencia(pedidoDto.getReferencia());
        pedido.setMetodoEnvio(pedidoDto.getMetodoEnvio() != null && !pedidoDto.getMetodoEnvio().isBlank()
                ? pedidoDto.getMetodoEnvio()
                : "Envío Estándar en Lima");
        pedido.setCostoEnvio(pedidoDto.getCostoEnvio() != null ? pedidoDto.getCostoEnvio() : 8.0);

        if (pedidoDto.getUsuarioId() != null) {
            usuarioRepository.findById(pedidoDto.getUsuarioId()).ifPresent(pedido::setUsuario);
        } else if (pedidoDto.getCorreo() != null && !pedidoDto.getCorreo().isBlank()) {
            usuarioRepository.findByEmailIgnoreCase(pedidoDto.getCorreo().trim()).ifPresent(pedido::setUsuario);
        }

        if (pedido.getUsuario() == null) {
            Usuario fallback = usuarioRepository.findByEmailIgnoreCase("admin@limabasics.pe").orElse(null);
            pedido.setUsuario(fallback);
        }

        return pedidoRepository.save(pedido);
    }
}
package com.example.limabasics.services;

import com.example.limabasics.dto.ProductoDTO;
import com.example.limabasics.entities.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoService {

    List<Producto> listarTodos();

    Optional<Producto> buscarPorId(Long id);

    Producto crear(ProductoDTO productoDto);

    Optional<Producto> actualizar(Long id, ProductoDTO productoDto);

    boolean eliminar(Long id);

    List<Producto> buscarPorCategoriaJpa(String categoria);

    List<Producto> buscarPorCategoriaNativo(String categoria);
}
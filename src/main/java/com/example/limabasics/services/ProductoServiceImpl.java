package com.example.limabasics.services;

import com.example.limabasics.dto.ProductoDTO;
import com.example.limabasics.entities.Producto;
import com.example.limabasics.repositories.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    @Override
    public Optional<Producto> buscarPorId(Long id) {
        return productoRepository.findById(id);
    }

    @Override
    public Producto crear(ProductoDTO productoDto) {
        Producto nuevoProducto = new Producto();
        nuevoProducto.setNombre(productoDto.nombre());
        nuevoProducto.setCategoria(productoDto.categoria());
        nuevoProducto.setPrecio(productoDto.precio());
        nuevoProducto.setImagen(productoDto.imagen());
        return productoRepository.save(nuevoProducto);
    }

    @Override
    public Optional<Producto> actualizar(Long id, ProductoDTO productoDto) {
        return productoRepository.findById(id).map(producto -> {
            producto.setNombre(productoDto.nombre());
            producto.setCategoria(productoDto.categoria());
            producto.setPrecio(productoDto.precio());
            producto.setImagen(productoDto.imagen());
            return productoRepository.save(producto);
        });
    }

    @Override
    public boolean eliminar(Long id) {
        if (productoRepository.existsById(id)) {
            productoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public List<Producto> buscarPorCategoriaJpa(String categoria) {
        return productoRepository.findByCategoria(categoria);
    }

    @Override
    public List<Producto> buscarPorCategoriaNativo(String categoria) {
        return productoRepository.buscarProductosPorCategoriaNativo(categoria);
    }
}
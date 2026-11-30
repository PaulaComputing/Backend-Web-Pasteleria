// Lógica de negocio del catálogo de productos.
package cl.duoc.pasteleria.service.backend.service;

import cl.duoc.pasteleria.service.backend.model.Producto;
import cl.duoc.pasteleria.service.backend.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    public Optional<Producto> buscar(String id) {
        return productoRepository.findById(id);
    }

    public Producto crear(Producto producto) {
        producto.setId(producto.getId().trim());
        if (productoRepository.existsById(producto.getId())) {
            throw new IllegalArgumentException("Ya existe un producto con ese código.");
        }
        return productoRepository.save(producto);
    }

    public Optional<Producto> actualizar(String id, Producto datos) {
        return productoRepository.findById(id).map(p -> {
            p.setNombre(datos.getNombre());
            p.setCategoria(datos.getCategoria());
            p.setDescripcion(datos.getDescripcion());
            p.setPrecio(datos.getPrecio());
            p.setStock(datos.getStock());
            p.setStockCritico(datos.getStockCritico());
            p.setImagen(datos.getImagen());
            return productoRepository.save(p);
        });
    }

    public boolean eliminar(String id) {
        if (!productoRepository.existsById(id)) {
            return false;
        }
        productoRepository.deleteById(id);
        return true;
    }
}

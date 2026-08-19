package crud.minicrud.service;

import crud.minicrud.model.Producto;
import java.util.List;
import java.util.Optional;

public interface InterfaceProductoService {
    
    Producto create(Producto producto);

    List<Producto> listAll();

    Optional<Producto> findBySku(Long sku);

    Optional<Producto> update(Long sku, Producto newData);

    boolean delete(Long sku);

}

package crud.minicrud.service;

import crud.minicrud.service.ProductoService;
import crud.minicrud.model.Producto;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductoService implements InterfaceProductoService {

    private final List<Producto> productos = new ArrayList<>();

    private final AtomicLong contSku = new AtomicLong(); //simula el autoincremento de una base de datos real (como el AUTO_INCREMENT de MySQL).

    @Override
    public Producto create(Producto producto){
        producto.setSku(contSku.incrementAndGet()); //primero suma 1 al contador, y después devuelve ese nuevo valor
        productos.add(producto); //inyectas" el sku generado al objeto que llegó del body,obj producto recibido como parámetro ahora tiene el sku.
        return producto;
    }

    @Override
    public List<Producto> listAll(){
        return productos;
    }

    @Override
    public Optional<Producto> findBySku(Long sku){
        return productos.stream()
                .filter(p -> p.getSku().equals(sku))
                .findFirst();
    }

    @Override
    public Optional<Producto> update(Long sku, Producto newData){
        return findBySku(sku).map(producto ->{
        producto.setName(newData.getName());
        producto.setPrice(newData.getPrice());
        producto.setQuantity(newData.getQuantity());
            return producto;
        });
    }

    @Override
    public boolean delete(Long sku){
        return productos.removeIf(p -> p.getSku().equals(sku));
    }

}

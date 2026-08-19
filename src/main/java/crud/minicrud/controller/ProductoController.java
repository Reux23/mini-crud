package crud.minicrud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import crud.minicrud.model.Producto;
import crud.minicrud.service.InterfaceProductoService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private InterfaceProductoService productoService;

    @GetMapping("productos")
    public List<Producto> listAll(){
        return productoService.listAll();
    }
    /**
     * ResponseEntity<Producto>
     * clase genérica de Spring que representa la respuesta HTTP completa
     * que le vas a mandar al cliente (Postman)
     * no solo los datos, sino todo el "paquete": status code, headers y body juntos.
     *
     * Por qué no devolver Producto directamente entonces
     * public Producto buscar(@PathVariable Long id) {
     * return productoService.buscarPorId(id).orElse(null);
     * compila y funciona, pero tiene un problema: Spring siempre respondería 200 OK,
     * incluso cuando el producto no existe y el body viene null.
     * Perderías la capacidad de decirle explícitamente al cliente "esto no existe"
     * mediante el status code — que es una de las cosas más importantes de una API REST bien diseñada.
     * ResponseEntity<Producto> te da ese control: el mismo método puede responder 200 + producto, o 404 + nada
     * según la situación, y sigues siendo consistente con el tipo de retorno declarado.
     */

    @GetMapping("/{sku}")
    public ResponseEntity<Producto> findSku(@PathVariable Long sku){
        return productoService.findBySku(sku)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build()); //// construye un ResponseEntity<Producto> vacío con status 404
    }

    @PostMapping("crearProducto")
    public ResponseEntity<Producto> create(@RequestBody Producto producto){
        Producto productoCreado = productoService.create(producto);
        return ResponseEntity.status(201).body(productoCreado);
    }

    @PutMapping("/{sku}")
    public ResponseEntity<Producto> update(@PathVariable Long sku){
        return productoService.update(sku, null)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    /**
     *
     * Cualquier método estático de ResponseEntity que no termine devolviendo directamente el objeto (como ok(body),
     * que sí te da el ResponseEntity completo de una) normalmente te da un builder intermedio,
     * y vas a necesitar .build() (si no lleva body) al final:
     * ResponseEntity.ok(producto) → ya es un ResponseEntity<Producto> completo, no necesita .build()
     * ResponseEntity.noContent() → builder, necesita .build()
     * ResponseEntity.notFound() → builder, necesita .build()
     * ResponseEntity.status(201) → builder, necesita .body(x) o .build()
     */

    public ResponseEntity<Void> delete(@PathVariable Long sku){
        boolean deleted = productoService.delete(sku);
        return deleted
            ? ResponseEntity.noContent().build()
            : ResponseEntity.notFound().build();
    }

}

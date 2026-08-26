package crud.minicrud.controller;

import crud.minicrud.dto.ProductoRequestDto;
import crud.minicrud.dto.ProductoResponseDto;
import crud.minicrud.service.InterfaceProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private InterfaceProductoService productoService;

    @GetMapping
    public List<ProductoResponseDto> listAll(){
        return productoService.listAll();
    }

    @PostMapping
    public ResponseEntity<ProductoResponseDto> create(@RequestBody ProductoRequestDto request){
        ProductoResponseDto creado = productoService.create(request);
        return ResponseEntity.status(201).body(creado);
    }

    @PutMapping("/{sku}")
    public ResponseEntity<ProductoResponseDto> update(@PathVariable Long sku, @RequestBody ProductoRequestDto request){
        return productoService.update(sku, request)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{sku}")
    public ResponseEntity<Void> delete(@PathVariable Long sku){
        boolean deleted = productoService.delete(sku);
        return deleted
            ? ResponseEntity.noContent().build()
            : ResponseEntity.notFound().build();
    }

    @GetMapping("/{sku}")
    public ResponseEntity<ProductoResponseDto> findBySku(@PathVariable Long sku){
        return productoService.findBySku(sku)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
}


}

package crud.minicrud.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoResponseDto {

// DTO de SALIDA: lo que la API devuelve al cliente. Este SÍ incluye
// sku, porque una vez creado el producto, el cliente lo necesita
// para hacer GET/PUT/DELETE de ese registro específico.

    private Long sku;
    private String name;
    private double price;
    private int quantity;
}

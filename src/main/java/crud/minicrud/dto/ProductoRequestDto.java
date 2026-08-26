package crud.minicrud.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoRequestDto {

// DTO de ENTRADA: representa lo que el cliente manda en el body
// de un POST o PUT. No tiene sku a propósito, porque ese valor
// lo genera Oracle, nunca lo decide quien consume la API.

    private String name;
    private double price;
    private int quantity;

}

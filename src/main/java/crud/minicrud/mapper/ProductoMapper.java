package crud.minicrud.mapper;

import crud.minicrud.dto.ProductoRequestDto;
import crud.minicrud.dto.ProductoResponseDto;
import crud.minicrud.entity.ProductoEntity;

// Clase utilitaria: solo tiene métodos estáticos, no guarda estado ni
// se instancia nunca con "new". Su única responsabilidad es traducir
// objetos entre las dos capas (DTO <-> Entity), para que ni el Service
// ni el Controller tengan que hacer ese mapeo "a mano" y repetido.
public class ProductoMapper {

    // Convierte lo que llega del cliente (DTO de entrada) en un objeto
    // listo para persistir (Entity). No seteamos sku aquí a propósito:
    // se queda en null hasta que Oracle lo genere al hacer save().
    public static ProductoEntity toEntity(ProductoRequestDto dto){
        ProductoEntity entity = new ProductoEntity();
        entity.setName(dto.getName());
        entity.setPrice(dto.getPrice());
        entity.setQuantity(dto.getQuantity());
        return entity;
    }

    // Convierte una Entity ya guardada (con su sku real asignado por
    // Oracle) en el DTO que se le devuelve al cliente por la API.
    public static ProductoResponseDto toResponseDto(ProductoEntity entity){
        return new ProductoResponseDto(
            entity.getSku(),
            entity.getName(),
            entity.getPrice(),
            entity.getQuantity());

    }
}

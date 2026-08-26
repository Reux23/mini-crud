package crud.minicrud.service;

import crud.minicrud.dto.ProductoRequestDto;
import crud.minicrud.dto.ProductoResponseDto;

import java.util.List;
import java.util.Optional;

public interface InterfaceProductoService {

    ProductoResponseDto create(ProductoRequestDto request);

    List<ProductoResponseDto> listAll();

    Optional<ProductoResponseDto> update(Long sku, ProductoRequestDto request);

    boolean delete(Long sku);

    Optional<ProductoResponseDto> findBySku(Long sku);

}
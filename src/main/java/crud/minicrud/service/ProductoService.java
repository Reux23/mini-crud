package crud.minicrud.service;


import crud.minicrud.dto.ProductoRequestDto;
import crud.minicrud.dto.ProductoResponseDto;
import crud.minicrud.entity.ProductoEntity;
import crud.minicrud.mapper.ProductoMapper;

import crud.minicrud.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

import java.util.Optional;


@Service
public class ProductoService implements InterfaceProductoService {


    @Autowired
    private ProductoRepository productoRepository;

    @Override
    public ProductoResponseDto create(ProductoRequestDto request){
        ProductoEntity entity = ProductoMapper.toEntity(request);

        ProductoEntity guardado = productoRepository.save(entity);

        return ProductoMapper.toResponseDto(guardado);
    }
    
    @Override
    public List<ProductoResponseDto> listAll(){

        return productoRepository.findAll()
                .stream()
                .map(ProductoMapper::toResponseDto)
                .toList();
    }

    @Override
    public Optional<ProductoResponseDto> update(Long sku, ProductoRequestDto request){
        return productoRepository.findById(sku)
                .map(entity -> {
                    entity.setName(request.getName());
                    entity.setPrice(request.getPrice());
                    entity.setQuantity(request.getQuantity());

                    ProductoEntity actualizado = productoRepository.save(entity);
                    return ProductoMapper.toResponseDto(actualizado);

                });
    }

    @Override
    public boolean delete(Long sku){
        if(productoRepository.existsById(sku)){
            productoRepository.deleteById(sku);
            return true;
        }

        return false;

    }

    @Override
    public Optional<ProductoResponseDto> findBySku(Long sku){
    return productoRepository.findById(sku)
            .map(ProductoMapper::toResponseDto);
    }

}

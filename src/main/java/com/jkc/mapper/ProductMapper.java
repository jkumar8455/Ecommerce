package com.jkc.mapper;

import com.jkc.dtos.ProductDTO;
import com.jkc.entities.Product;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDTO toDto(Product product);
    List<ProductDTO> toDtos(List<Product> products);

    Product toEntity(ProductDTO productDTO);
}

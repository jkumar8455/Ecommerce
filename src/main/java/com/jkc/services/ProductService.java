package com.jkc.services;

import com.jkc.dtos.ProductDTO;

import java.util.List;

public interface ProductService {
    ProductDTO saveProduct(ProductDTO productDTO);
    ProductDTO updateProduct(ProductDTO productDTO,Long id);
    void deleteProductById(Long id);
    List<ProductDTO> getAllProducts();

    ProductDTO getProductById(Long id);
}

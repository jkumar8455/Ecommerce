package com.jkc.services.impl;

import com.jkc.dtos.ProductDTO;
import com.jkc.entities.Product;
import com.jkc.exceptions.ResourceNotFoundException;
import com.jkc.mapper.ProductMapper;
import com.jkc.repo.ProductRepo;
import com.jkc.services.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

    private ProductRepo productRepo;

    private ProductMapper productMapper;

    @Override
    public ProductDTO saveProduct(ProductDTO productDTO) {
        Product product = productMapper.toEntity(productDTO);
        Product savedProduct = productRepo.save(product);
        return productMapper.toDto(savedProduct);
    }

    @Override
    public ProductDTO updateProduct(ProductDTO productDTO, Long id) {
        productRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product does not exist with id " + id));
        productDTO.setId(id);
        Product product = productMapper.toEntity(productDTO);
        Product updatedProduct = productRepo.save(product);
        return productMapper.toDto(updatedProduct);
    }

    @Override
    public void deleteProductById(Long id) {
        Product product = productRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product does not exist with id " + id));
        productRepo.delete(product);
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        List<Product> products = productRepo.findAll();
        return productMapper.toDtos(products);
    }

    @Override
    public ProductDTO getProductById(Long id) {
        Product product = productRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product does not exist with id " + id));
        return productMapper.toDto(product);
    }
}

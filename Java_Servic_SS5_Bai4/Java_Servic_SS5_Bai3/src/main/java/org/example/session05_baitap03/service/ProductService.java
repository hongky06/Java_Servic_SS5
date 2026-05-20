package org.example.session05_baitap03.service;


import org.example.session05_baitap03.model.dto.ProductDTO;
import org.example.session05_baitap03.model.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<Product> getAllProducts();
    Optional<Product> getProductById(Long id);
    Product createProduct(ProductDTO productDTO);
    Optional<Product> updateProduct(Long id, ProductDTO productDTO);
    Optional<Product> patchProduct(Long id, ProductDTO productDTO);
    boolean deleteProduct(Long id);
}
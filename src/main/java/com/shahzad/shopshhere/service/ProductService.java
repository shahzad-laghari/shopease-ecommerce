package com.shahzad.shopshhere.service;



import com.shahzad.shopshhere.dto.ProductDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {

    ProductDTO createProduct(ProductDTO productDTO);

    ProductDTO updateProduct(Long id, ProductDTO productDTO);

    void deleteProduct(Long id);

    ProductDTO getProductById(Long id);

    Page<ProductDTO> getAllProducts(Pageable pageable);

    List<ProductDTO> getLatestProducts();

    List<ProductDTO> getProductsByCategory(Long categoryId);

    Page<ProductDTO> searchProducts(String keyword, Pageable pageable);
}
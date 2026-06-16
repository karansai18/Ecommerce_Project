package com.example.securitydemo.service;

import com.example.securitydemo.payload.ProductDTO;
import com.example.securitydemo.payload.ProductResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface ProductService {
    ProductDTO addProduct(Long categoryId, ProductDTO product);

    ProductDTO addProductAsSeller(Long categoryId, ProductDTO product);

    ProductResponse getAllProducts(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    ProductResponse getAllProductsForSeller(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    ProductResponse searchByCategory(Long categoryId, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    ProductResponse searchProductByKeyword(String keyword, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    ProductDTO getProductById(Long productId);

    ProductDTO updateProduct(Long productId, ProductDTO product);

    ProductDTO updateProductAsSeller(Long productId, ProductDTO product);

    ProductDTO deleteProduct(Long productId);

    ProductDTO deleteProductAsSeller(Long productId);

    ProductDTO updateProductImage(Long productId, MultipartFile image) throws IOException;

    ProductDTO updateProductImageAsSeller(Long productId, MultipartFile image) throws IOException;
}

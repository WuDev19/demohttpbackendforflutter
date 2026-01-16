package com.example.demohttpbackend.service;

import com.example.demohttpbackend.dto.request.ProductRequest;
import com.example.demohttpbackend.dto.response.ProductResponse;
import com.example.demohttpbackend.entity.Product;

import java.util.List;

public interface ProductService {

    ProductResponse addProduct(ProductRequest productRequest);
    List<ProductResponse> getAll();
    ProductResponse updateProduct(Integer id, ProductRequest productRequest);
    ProductResponse patchProduct(Integer id, ProductRequest productRequest);
    void delete(Integer id);
    ProductResponse findById(Integer id);

}

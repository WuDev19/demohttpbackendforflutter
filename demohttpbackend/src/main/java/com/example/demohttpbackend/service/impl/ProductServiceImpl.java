package com.example.demohttpbackend.service.impl;

import com.example.demohttpbackend.dto.request.ProductRequest;
import com.example.demohttpbackend.dto.response.ProductResponse;
import com.example.demohttpbackend.entity.Product;
import com.example.demohttpbackend.exception.ResourceNotFoundException;
import com.example.demohttpbackend.repository.ProductRepository;
import com.example.demohttpbackend.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public ProductResponse addProduct(ProductRequest productRequest) {
        Product product = new Product();
        product.setTenNguoiBan(productRequest.getTenNguoiBan());
        product.setGiamgia(productRequest.getGiamgia());
        product.setGiaSp(productRequest.getGiaSp());
        product.setThumbnail(productRequest.getThumbnail());
        product.setMotaSp(productRequest.getMotaSp());
        Product saveProduct = productRepository.save(product); //ko tự refresh khi save, phải refresh thì mới có giá trị từ db, ko thì nó vẫn lấy trong ram
        return new ProductResponse(
                saveProduct.getMaSp(),
                saveProduct.getTenNguoiBan(),
                saveProduct.getGiaSp(),
                saveProduct.getMotaSp(),
                saveProduct.getThumbnail(),
                saveProduct.getGiamgia(),
                0
        );
    }

    @Override
    public List<ProductResponse> getAll() {
        return productRepository.findAll().stream().map(
                product -> new ProductResponse(
                        product.getMaSp(),
                        product.getTenNguoiBan(),
                        product.getGiaSp(),
                        product.getMotaSp(),
                        product.getThumbnail(),
                        product.getGiamgia(),
                        product.getNumberBought())
        ).toList();
    }

    @Override
    public ProductResponse updateProduct(Integer id, ProductRequest productRequest) {
        Product product = productRepository.findById(id).orElseThrow();
        product.setMotaSp(productRequest.getMotaSp());
        product.setThumbnail(productRequest.getThumbnail());
        product.setGiamgia(productRequest.getGiamgia());
        product.setTenNguoiBan(productRequest.getTenNguoiBan());
        product.setGiaSp(productRequest.getGiaSp());
        Product save = productRepository.save(product);
        return new ProductResponse(
                save.getMaSp(),
                save.getTenNguoiBan(),
                save.getGiaSp(),
                save.getMotaSp(),
                save.getThumbnail(),
                save.getGiamgia(),
                save.getNumberBought()
        );
    }

    @Override
    public ProductResponse patchProduct(Integer id, ProductRequest productRequest) {
        Product product = productRepository.findById(id).orElseThrow();
        if (productRequest.getGiamgia() != null) {
            product.setGiamgia(productRequest.getGiamgia());
        }
        if (productRequest.getTenNguoiBan() != null) {
            product.setTenNguoiBan(productRequest.getTenNguoiBan());
        }
        if (productRequest.getThumbnail() != null) {
            product.setThumbnail(productRequest.getThumbnail());
        }
        if (productRequest.getMotaSp() != null) {
            product.setMotaSp(productRequest.getMotaSp());
        }
        if (productRequest.getGiaSp() != null) {
            product.setGiaSp(productRequest.getGiaSp());
        }
        Product save = productRepository.save(product);
        return new ProductResponse(
                save.getMaSp(),
                save.getTenNguoiBan(),
                save.getGiaSp(),
                save.getMotaSp(),
                save.getThumbnail(),
                save.getGiamgia(),
                save.getNumberBought()
        );
    }

    @Override
    public void delete(Integer id) {
        productRepository.deleteById(id);
    }

    @Override
    public ProductResponse findById(Integer id) {
        return productRepository.findById(id).map(product ->
                        new ProductResponse(
                                product.getMaSp(),
                                product.getTenNguoiBan(),
                                product.getGiaSp(),
                                product.getMotaSp(),
                                product.getThumbnail(),
                                product.getGiamgia(),
                                product.getNumberBought()))
                .orElseThrow(() ->
                        new ResourceNotFoundException("Can't find product")
                );
    }

}

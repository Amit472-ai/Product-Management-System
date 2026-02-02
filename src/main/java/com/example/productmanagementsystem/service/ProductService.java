package com.example.productmanagementsystem.service;

import com.example.productmanagementsystem.model.ProductModel;
import com.example.productmanagementsystem.repository.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepo repository;

    public ProductService(ProductRepo repository) {
        this.repository = repository;
    }
    //Create
    public ProductModel addProduct(ProductModel product){
        return repository.save(product);
    }

    public List<ProductModel> getProducts(){
        return repository.findAll();
    }

    public ProductModel updateProduct(String id , ProductModel product){
        ProductModel existingProduct = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No Product Found"));

        existingProduct.setName(product.getName());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setProductQuantity(product.getProductQuantity());

        return repository.save(existingProduct);
    }

    public ProductModel deleteProduct(String id) {

        ProductModel product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        repository.deleteById(id);

        return product;
    }
}

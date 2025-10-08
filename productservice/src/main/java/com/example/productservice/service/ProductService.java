package com.example.productservice.service;

import com.example.productservice.model.Product;
import com.example.productservice.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repo) {
        this.repository = repo;
    }
    public List<Product> getAll(){
        return repository.findAll();
    }

    public Product getById(long id){
        return repository.findById(id).
                orElseThrow(() -> new RuntimeException("Product with id " + id + " does not exist"));
    }

    public Product create(Product product){
        return repository.save(product);
    }

    public Product update(Long id, Product updatedProduct){
        Product existing = repository.findById(id).
                orElseThrow(()-> new RuntimeException("Product with id " + id + " does not exist"));

        existing.setName(updatedProduct.getName());
        existing.setPrice(updatedProduct.getPrice());
        existing.setStock(updatedProduct.getStock());

        return repository.save(existing);
    }

    public void delete(Long id){
        if(!repository.existsById(id)){

        }
        repository.deleteById(id);
    }
}

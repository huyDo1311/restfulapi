package com.example.restfulapi.service;

import com.example.restfulapi.enity.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductService {
    private Map<Long, Product> products = new HashMap<>();
    private long nextId = 1;

    public List<Product> getAll(){
        return new ArrayList<>(products.values());
    }

    public Product add(Product product){
        product.setId(nextId ++);
        products.put(product.getId(),product);
        return product;
    }

    public Product getById(Long id){
        return products.get(id);
    }

    public Product update(Long id, Product updateproduct){
        Product existing = products.get(id);
        if(existing != null){
            existing.setName(updateproduct.getName());
            existing.setPrice(updateproduct.getPrice());
            return existing;
        }
        return null;
    }

    public boolean delete(Long id){
        return products.remove(id) != null;
    }

}

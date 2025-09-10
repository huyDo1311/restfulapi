package com.example.restfulapi.repository;

import com.example.restfulapi.enity.Customer;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class CustomerRepository {
    private Map<Long, Customer> customers = new HashMap<>();
    private long nextId = 1;

    public List<Customer> findAll() {
        return new ArrayList<>(customers.values());
    }

    public Optional<Customer> findById(Long id) {
        return Optional.ofNullable(customers.get(id));
    }

    public Customer save(Customer customer){
        if(customer.getId() == null){
            customer.setId(nextId++);
        }
        customers.put(customer.getId(),customer);
        return customer;
    }

    public void deleteById(Long id){
        customers.remove(id);
    }
}

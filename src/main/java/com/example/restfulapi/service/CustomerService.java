package com.example.restfulapi.service;

import com.example.restfulapi.enity.Customer;
import com.example.restfulapi.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo){
        this.repo = repo;
    }

    public List<Customer> getAll(){
        return repo.findAll();
    }

    public Customer getById(Long id){
        return repo.findById(id).orElse(null);
    }

    public Customer add(Customer customer){
        return repo.save(customer);
    }

    public Customer update(Long id, Customer customer){
        Customer existing = repo.findById(id).orElse(null);
        if(existing == null) return null;
        existing.setName(customer.getName());
        existing.setPhone(customer.getPhone());
        return repo.save(existing);
    }

    public boolean delete(Long id){
        if(repo.findById(id).isPresent()){
            repo.deleteById(id);
            return true;
        }
        return false;
    }

}

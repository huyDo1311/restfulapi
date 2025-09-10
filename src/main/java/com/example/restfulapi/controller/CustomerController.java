package com.example.restfulapi.controller;

import com.example.restfulapi.enity.Customer;
import com.example.restfulapi.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService service){
        this.customerService = service;
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getAll(){
        return ResponseEntity.ok(customerService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        Customer c = customerService.getById(id);
        if(c == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Customer not fond");
        }
        return ResponseEntity.ok(c);
    }

    @PostMapping
    public ResponseEntity<Customer> add(@RequestBody Customer customer){
        return ResponseEntity.status(HttpStatus.CREATED).body(customerService.add(customer));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Customer customer){
        Customer update = customerService.update(id,customer);
        if(update == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Customer not fond");
        }
        return ResponseEntity.ok(update);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        if(!customerService.delete(id)){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Customer not found");
        }
        return ResponseEntity.noContent().build();
    }
}

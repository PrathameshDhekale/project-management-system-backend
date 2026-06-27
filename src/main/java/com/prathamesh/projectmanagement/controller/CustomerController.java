package com.prathamesh.projectmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.prathamesh.projectmanagement.dto.CustomerDTO;
import com.prathamesh.projectmanagement.entity.Customer;
import com.prathamesh.projectmanagement.service.CustomerService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:5174")
@RestController
@RequestMapping("/api/customers")
@Validated
public class CustomerController {

    @Autowired
    private CustomerService customerService;
    
    @PostMapping
    public ResponseEntity<Customer> saveCustomer(@Valid @RequestBody CustomerDTO customerDTO) {

        Customer savedCustomer = customerService.saveCustomer(customerDTO);

        return new ResponseEntity<>(savedCustomer, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {

        List<Customer> customers = customerService.getAllCustomers();

        return ResponseEntity.ok(customers);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Integer id) {

        Customer customer = customerService.getCustomerById(id);

        return ResponseEntity.ok(customer);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Integer id,
                                                   @Valid @RequestBody CustomerDTO customerDTO) {

        Customer updatedCustomer = customerService.updateCustomer(id, customerDTO);

        return ResponseEntity.ok(updatedCustomer);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Integer id) {

        customerService.deleteCustomer(id);

        return ResponseEntity.ok("Customer Deleted Successfully");
    }
}

package com.prathamesh.projectmanagement.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prathamesh.projectmanagement.dto.CustomerDTO;
import com.prathamesh.projectmanagement.entity.Customer;
import com.prathamesh.projectmanagement.exception.ResourceNotFoundException;
import com.prathamesh.projectmanagement.repository.CustomerRepository;

@Service
public class CustomerService {

	private static final Logger logger =
            LoggerFactory.getLogger(CustomerService.class);
    
    @Autowired
    private CustomerRepository customerRepository;

    public Customer saveCustomer(CustomerDTO customerDTO) {

        logger.info("Saving Customer...");

        Customer customer = new Customer();

        customer.setCustomerName(customerDTO.getCustomerName());
        customer.setEmail(customerDTO.getEmail());
        customer.setPhone(customerDTO.getPhone());

        Customer savedCustomer = customerRepository.save(customer);

        logger.info("Customer Saved Successfully");

        return savedCustomer;
    }  
        public List<Customer> getAllCustomers() {

            logger.info("Fetching all customers");

            return customerRepository.findAll();
        }
        
        public Customer getCustomerById(Integer id) {

            logger.info("Fetching customer with ID: {}", id);

            Optional<Customer> customer = customerRepository.findById(id);

            if (customer.isPresent()) {
                return customer.get();
            }

            throw new ResourceNotFoundException("Customer not found with ID: " + id);
        }
        
        public Customer updateCustomer(Integer id, CustomerDTO customerDTO) {

            logger.info("Updating customer with ID: {}", id);

            Customer customer = customerRepository.findById(id)
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Customer not found with ID: " + id));

            customer.setCustomerName(customerDTO.getCustomerName());
            customer.setEmail(customerDTO.getEmail());
            customer.setPhone(customerDTO.getPhone());

            Customer updatedCustomer = customerRepository.save(customer);

            logger.info("Customer Updated Successfully");

            return updatedCustomer;
        }
        public void deleteCustomer(Integer id) {

            logger.info("Deleting customer with ID: {}", id);

            Customer customer = customerRepository.findById(id)
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Customer not found with ID: " + id));

            customerRepository.delete(customer);

            logger.info("Customer Deleted Successfully");
        }
    }


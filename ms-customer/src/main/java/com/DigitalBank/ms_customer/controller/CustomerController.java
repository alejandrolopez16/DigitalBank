package com.DigitalBank.ms_customer.controller;

import com.DigitalBank.ms_customer.entity.Customer;
import com.DigitalBank.ms_customer.service.customerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;   

@RestController
@RequestMapping("/api/customers") 

public class CustomerController {
    
    private final customerService customerService;

    public CustomerController(customerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerCustomer(@RequestBody Customer newCustomer) {
        try {
            Customer savedCustomer = customerService.regiCustomer(newCustomer);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedCustomer); // Devuelve el cliente registrado con un código 201 Created
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage()); // Devuelve el mensaje de error con un código 400 Bad Request
        }
    }
}

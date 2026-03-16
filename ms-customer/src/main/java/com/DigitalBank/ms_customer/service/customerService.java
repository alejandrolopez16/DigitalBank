package com.DigitalBank.ms_customer.service;


import com.DigitalBank.ms_customer.entity.Customer;
import com.DigitalBank.ms_customer.repository.CustomerRepository;
import org.springframework.stereotype.Service;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; //Se comenta, ya que para hacer pruebas, se deshabilitó la dependencia de security

import java.time.LocalDate;
import java.time.Period;


@Service

public class customerService {
    private final CustomerRepository customerRepository;

    public customerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
public Customer regiCustomer(Customer newCustomer){

    int age=Period.between(newCustomer.getBirthDate(), LocalDate.now()).getYears();
    if(age<18){
        throw new IllegalArgumentException("Error,el cliente debe ser mayor de 18 años para registrarse");
    }
    if(customerRepository.existsByEmail(newCustomer.getEmail())){
        throw new IllegalArgumentException("Error, el correo electrónico ya está registrado");
    }
    if (customerRepository.existsByDocumentNumber(newCustomer.getDocumentNumber())){
        throw new IllegalArgumentException("Error, el número de documento ya está registrado");
    }
    newCustomer.setStatus("PENDING");
    return customerRepository.save(newCustomer);
}
}

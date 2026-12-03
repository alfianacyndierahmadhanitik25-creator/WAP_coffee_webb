
package com.luma.api.controller;

import com.luma.api.entity.Customer;
import com.luma.api.service.CustomerService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // READ: Mengambil semua customer
    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {

        return ResponseEntity.ok(
                customerService.getAllCustomers()
        );
    }

    // READ: Mengambil customer berdasarkan ID
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(
                customerService.getCustomerById(id)
        );
    }

    // READ: Mengambil customer berdasarkan user ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<Customer> getCustomerByUserId(
            @PathVariable Integer userId) {

        return ResponseEntity.ok(
                customerService.getCustomerByUserId(userId)
        );
    }

    // CREATE: Menambahkan customer
    @PostMapping
    public ResponseEntity<Customer> createCustomer(
            @RequestBody Customer customer) {

        Customer newCustomer =
                customerService.createCustomer(customer);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(newCustomer);
    }

    // UPDATE: Mengubah customer
    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(
            @PathVariable Integer id,
            @RequestBody Customer customer) {

        return ResponseEntity.ok(
                customerService.updateCustomer(id, customer)
        );
    }

    // DELETE: Menghapus customer
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(
            @PathVariable Integer id) {

        customerService.deleteCustomer(id);

        return ResponseEntity.noContent().build();
    }
}

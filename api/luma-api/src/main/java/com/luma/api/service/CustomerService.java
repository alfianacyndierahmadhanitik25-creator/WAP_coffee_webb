
package com.luma.api.service;

import com.luma.api.entity.Customer;
import com.luma.api.repository.CustomerRepository;
import com.luma.api.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;

    public CustomerService(
            CustomerRepository customerRepository,
            UserRepository userRepository) {

        this.customerRepository = customerRepository;
        this.userRepository = userRepository;
    }

    // READ: Mengambil semua customer
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    // READ: Mengambil customer berdasarkan ID
    public Customer getCustomerById(Integer id) {
        return customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Customer tidak ditemukan"
                        ));
    }

    // READ: Mengambil customer berdasarkan user ID
    public Customer getCustomerByUserId(Integer userId) {
        return customerRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Customer tidak ditemukan"
                        ));
    }

    // CREATE: Menambahkan customer
    public Customer createCustomer(Customer customer) {

        if (!userRepository.existsById(customer.getUserId())) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User tidak ditemukan"
            );
        }

        validateGender(customer.getGender());

        return customerRepository.save(customer);
    }

    // UPDATE: Mengubah data customer
    public Customer updateCustomer(
            Integer id,
            Customer customerDetails) {

        Customer existingCustomer = getCustomerById(id);

        if (!userRepository.existsById(customerDetails.getUserId())) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User tidak ditemukan"
            );
        }

        validateGender(customerDetails.getGender());

        existingCustomer.setUserId(customerDetails.getUserId());
        existingCustomer.setGender(customerDetails.getGender());
        existingCustomer.setAddress(customerDetails.getAddress());
        existingCustomer.setDateOfBirth(customerDetails.getDateOfBirth());

        return customerRepository.save(existingCustomer);
    }

    // DELETE: Menghapus customer
    public void deleteCustomer(Integer id) {

        Customer existingCustomer = getCustomerById(id);

        customerRepository.delete(existingCustomer);
    }

    // Validasi gender
    private void validateGender(String gender) {

        if (gender == null ||
                (!gender.equals("P") && !gender.equals("L"))) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Gender harus P atau L"
            );
        }
    }
}

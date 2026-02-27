package com.anhka.manage_hotel.service;

import com.anhka.manage_hotel.entity.Customer;

import java.util.List;
import java.util.Map;

public interface CustomerService {
    List<Customer> getAllCustomers();
    Customer getCustomerById(Long id);
    Customer addCustomer(Customer customer);
    Customer updateCustomer(Customer customer, Long id);
    Customer patchCustomer(Long id, Map<String, Object> updates);
    void deleteCustomer(Long id);
}

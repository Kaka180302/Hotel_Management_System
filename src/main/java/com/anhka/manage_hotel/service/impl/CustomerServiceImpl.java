package com.anhka.manage_hotel.service.impl;

import com.anhka.manage_hotel.entity.Customer;
import com.anhka.manage_hotel.repository.CustomerRepository;
import com.anhka.manage_hotel.service.CustomerService;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
public class CustomerServiceImpl implements CustomerService {

    private CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }
    @Override
    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }

    @Override
    public Customer getCustomerById(Long id){
        return customerRepository.findById(id).orElse(null);
    }

    @Override
    public Customer addCustomer(Customer customer){
        return customerRepository.save(customer);
    }

    @Override
    public Customer updateCustomer(Customer newCustomer, Long id){
        Customer customer = customerRepository.findById(id).orElse(null);

        if(customer != null){
            customer.setName(newCustomer.getName());
            customer.setGender(newCustomer.getGender());
            customer.setBirthday(newCustomer.getBirthday());
            customer.setPhone(newCustomer.getPhone());
            customer.setAddress(newCustomer.getAddress());
            customer.setEmail(newCustomer.getEmail());
            customer.setIdentityCard(newCustomer.getIdentityCard());
            customer.setNationality(newCustomer.getNationality());
            customer.setNote(newCustomer.getNote());

            return customerRepository.save(customer);
        }

        return null;
    }

    @Override
    public Customer patchCustomer(Long id, Map<String, Object> updates){
        Customer customer = customerRepository.findById(id).orElse(null);

        if(customer != null){
            updates.forEach((key, value) -> {
                Field field = ReflectionUtils.findField(Customer.class, key);

                if (field != null){
                    field.setAccessible(true);

                    if (key.equals("birthday") && value instanceof String){
                        ReflectionUtils.setField(field, customer, LocalDate.parse((String) value));
                    } else {
                        ReflectionUtils.setField(field, customer, value);
                    }
                }
            });
            return customerRepository.save(customer);
        }
        return null;
    }

    @Override
    public void deleteCustomer(Long id){
        customerRepository.deleteById(id);
    }
}

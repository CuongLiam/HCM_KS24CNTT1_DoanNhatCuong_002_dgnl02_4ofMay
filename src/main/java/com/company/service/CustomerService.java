package com.company.service;

import com.company.model.Customer;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {

    public final List<Customer> list = new ArrayList<>();
    private Long id = 1L;

    public List<Customer> findAll(){
        return list;
    }

    public void save(Customer customer){
        customer.setId(id++);
        list.add(customer);
    }

    public Customer findById(Long id){
        return list.stream().filter(customer -> customer.getId().equals(id))
                .findFirst().orElse(null);
    }

    public void delete(Long id){
        list.removeIf(customer -> customer.getId().equals(id));
    }

    public void update(Customer customer){
        delete(customer.getId());
        list.add(customer);
    }


}

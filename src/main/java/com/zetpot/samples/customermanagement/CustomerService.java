package com.zetpot.samples.customermanagement;

import java.util.ArrayList;
import java.util.List;

public class CustomerService {

    private final List<Customer> customers = new ArrayList<>();
    private int nextId = 1;

    public Customer addCustomer(
            String name, String email, String phone
    ) {
        Customer customer = new Customer(
                nextId++, name, email, phone
        );
        customers.add(customer);
        return customer;
    }

    public List<Customer> getAllCustomers(){
        return new ArrayList<>(customers);
    }
    public Customer findCustomerById(int id){
        for (Customer customer: customers){
            if(customer.getId() == id){
                return customer;
            }
        }
        return null;
    }

    public boolean updateCustomer(
            int id, String name, String email, String phone
    ) {
        Customer customer = findCustomerById(id);
        if (customer == null){
            return false;
        }
        customer.setName(name);
        customer.setEmail(email);
        customer.setPhone(phone);

        return true;
    }

    public boolean deleteCustomer (int id){
        Customer customer = findCustomerById(id);

        if (customer == null){
            return false;
        }
        customers.remove(customer);
        return true;
    }

}

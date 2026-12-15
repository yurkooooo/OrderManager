package org.example.repository;

import org.example.model.Customer;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class CustomerRepository {
    private final List<Customer> customers = new ArrayList<>();

    public void save(Customer customer) {
        if (customer != null
                && customer.getEmail() != null
                && !customer.getEmail().isBlank()
                && !existsById(customer.getCustomer_id())
                && findByEmail(customer.getEmail()).isEmpty()) {

            customers.add(customer);
        }
    }

    public Optional<Customer> findById(long id){
        for(Customer customer : customers){
            if(customer.getCustomer_id() == id){
                return Optional.of(customer);
            }
        }
        return Optional.empty();
    }

    public List <Customer> findAll(){
        List <Customer> searchedCustomers = new ArrayList<>();
        for(Customer customer : customers){
            searchedCustomers.add(customer);
        }
        return searchedCustomers;
    }

    public void deleteById(long id){
        customers.removeIf(customer -> customer.getCustomer_id() == id);

    }

    public boolean existsById(long id){
        for(Customer customer : customers) {
            if (customer.getCustomer_id() == id) {
                return true;
            }
        }
        return false;
    }

    public Optional<Customer> findByEmail(String email) {
        for (Customer customer : customers) {
            if (Objects.equals(customer.getEmail(), email)) {
                return Optional.of(customer);
            }
        }
        return Optional.empty();
    }
}

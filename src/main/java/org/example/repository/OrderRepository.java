package org.example.repository;

import org.example.enums.OrderStatus;
import org.example.model.Customer;
import org.example.model.Order;
import org.example.repository.CustomerRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OrderRepository {
    private final List<Order> orders = new ArrayList<>();

    public void save(Order order) {
        if(order != null
                && !existsById(order.getOrderId())
                &&order.getCustomerId() >= 1
                && order.getItems() != null
                &&!order.getItems().isEmpty()){
            orders.add(order);
        }
    }

    public Optional<Order> findById(long id){
        for(Order order : orders){
            if(order.getOrderId() == id){
                return Optional.of(order);
            }
        }
        return Optional.empty();
    }

    public List <Order> findAll(){
        List <Order> searchedOrders = new ArrayList<>();
        for(Order order : orders){
            searchedOrders.add(order);
        }
        return searchedOrders;
    }

    public void deleteById(long id){
        orders.removeIf(order -> order.getOrderId() == id);

    }

    public boolean existsById(long id){
        for(Order order : orders) {
            if (order.getOrderId() == id) {
                return true;
            }
        }
        return false;
    }

    public List<Order> findByCustomerId(long customerId){
        List <Order> ordersForCustomerWithId = new ArrayList<>();
        for(Order order : orders){
            if(order.getCustomerId() == customerId){
                ordersForCustomerWithId.add(order);
            }
        }
        return ordersForCustomerWithId;
    }

    public List <Order> findByStatus(OrderStatus status){
        List <Order> ordersForCustomerWithStatus = new ArrayList<>();
        for(Order order : orders){
            if(order.getOrderStatus() == status){
                ordersForCustomerWithStatus.add(order);
            }
        }
        return ordersForCustomerWithStatus;
    }
}

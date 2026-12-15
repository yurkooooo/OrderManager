package org.example.repository;

import org.example.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductRepository {
    private final List<Product> products = new ArrayList<>();


    public void save(Product product) {
        if (product != null && !existsById(product.getProduct_id())) {
            products.add(product);
        }
    }

    public Optional<Product> findById(long id){
        for(Product product : products){
            if(product.getProduct_id() == id){
                return Optional.of(product);
            }
        }
        return Optional.empty();
    }

    public List <Product> findAll(){
        List <Product> searchedProducts = new ArrayList<>();
        for(Product product : products){
            searchedProducts.add(product);
        }
        return searchedProducts;
    }

    public void deleteById(long id){
        products.removeIf(product -> product.getProduct_id() == id);

    }

    public boolean existsById(long id){
        for(Product product : products) {
            if (product.getProduct_id() == id) {
                return true;
            }
        }
        return false;
    }
}

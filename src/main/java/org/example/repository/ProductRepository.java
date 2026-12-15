package org.example.repository;

import lombok.AllArgsConstructor;
import org.example.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class ProductRepository {
    private List<Product> products = new ArrayList<>();


    public void save(Product product){
        if(product != null && existsById(product.getProduct_id()) != true){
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
        for(Product product : products){
            if(products.isEmpty()){
                System.out.println("List is empty");
                return List.of();
            }else{
            return  products;
            }

        }
        return List.of();
    }

    public void deleteById(long id){
        for(Product product : products){
            if(product.getProduct_id() == id){
                products.remove(product);
            }
        }
    }

    public boolean existsById(long id){
        for(Product product : products) {
            if (product.getProduct_id() == id) {
                System.out.println("Product exist");
                return true;
            }
        }
        return false;
    }
}

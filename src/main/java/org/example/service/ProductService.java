package org.example.service;

import lombok.AllArgsConstructor;
import org.example.model.Product;
import org.example.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public void addProduct(Product product){
        if(product != null
                && product.getProductPrice() != null
                && product.getProductPrice().compareTo(BigDecimal.ZERO) > 0
                && product.getProductQuantity() >= 0){
            productRepository.save(product);
        }
    }

    public Optional<Product> getProductById(long id){
        if( id <= 0 ){
            return Optional.empty();
        }
        return productRepository.findById(id);
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public void deleteProduct(long id){
        if(id > 0 && productRepository.existsById(id)){
            productRepository.deleteById(id);
        }
    }

    public boolean isProductAvailable(long productId, int requestedQuantity) {
        if (productId <= 0 || requestedQuantity <= 0) {
            return false;
        }

        Optional<Product> product = productRepository.findById(productId);

        if (product.isEmpty()) {
            return false;
        }

        Product foundProduct = product.get();

        return foundProduct.isProductAvailable()
                && foundProduct.getProductQuantity() >= requestedQuantity;
    }

    public boolean updateProductPrice(long productId, BigDecimal newPrice){
        if (productId <= 0) {
            return false;
        }
        if(newPrice == null || newPrice.compareTo(BigDecimal.ZERO) <= 0 ){
            return false;
        }

        Optional<Product> product = productRepository.findById(productId);

        if (product.isEmpty()) {
            return false;
        }

        Product foundProduct = product.get();
        foundProduct.setProductPrice(newPrice);
        return true;
    }

}

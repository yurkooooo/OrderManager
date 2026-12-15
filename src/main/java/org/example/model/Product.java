package org.example.model;

import lombok.*;
import org.example.enums.ProductCategory;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@AllArgsConstructor
public class Product {
    @EqualsAndHashCode.Include
    private long product_id;
    public String productName;
    public String productDescription;
    public ProductCategory productCategory;
    public BigDecimal productPrice;
    public int productQuantity;
    public boolean isProductAvailable;
}

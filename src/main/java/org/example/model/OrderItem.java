package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
@Setter
public class OrderItem {
    public long productIdForOrder;
    public String productNameForOrder;
    public int productQuantityForOrder;
    public BigDecimal unitPrice;
}

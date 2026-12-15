package org.example.model;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.example.enums.OrderStatus;

import java.time.LocalDateTime;
import java.util.List;

@ToString
@AllArgsConstructor
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Order {
    @ToString.Include
private long orderId;
    @ToString.Include
private long customerId;
private List<OrderItem> items;
private LocalDateTime orderDate;
private OrderStatus orderStatus;
}

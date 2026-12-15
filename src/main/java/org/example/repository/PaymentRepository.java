package org.example.repository;


import org.example.enums.PaymentStatus;
import org.example.model.Payment;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PaymentRepository {

    private final List<Payment> payments = new ArrayList<>();

    public void save(Payment payment) {
        if(payment != null
                && !existsById(payment.getPaymentId())
                && payment.getPaymentId() >= 1
                && payment.getOrderId() >= 1
                && payment.getAmount() != null
                && payment.getAmount().compareTo(BigDecimal.ZERO) > 0
                && payment.getPaymentMethod() != null
                && payment.getPaymentStatus() != null)
        {
            payments.add(payment);
        }
    }

    public Optional<Payment> findById(long id){
        for(Payment payment : payments){
            if(payment.getPaymentId() == id){
                return Optional.of(payment);
            }
        }
        return Optional.empty();
    }

    public List <Payment> findAll(){
        List <Payment> searchedPayments = new ArrayList<>();
        for(Payment payment : payments){
            searchedPayments.add(payment);
        }
        return searchedPayments;
    }

    public void deleteById(long id){
        payments.removeIf(payment -> payment.getPaymentId() == id);
    }

    public boolean existsById(long id){
        for(Payment payment : payments) {
            if (payment.getPaymentId() == id) {
                return true;
            }
        }
        return false;
    }

    public List<Payment> findByOrderId(long orderId){
        List <Payment> paymentsByOrderId = new ArrayList<>();
        for(Payment payment : payments){
            if(payment.getOrderId() == orderId){
                paymentsByOrderId.add(payment);
            }
        }
        return paymentsByOrderId;
    }

    public List<Payment> findByStatus(PaymentStatus status) {
        List<Payment> paymentsByPaymentStatus = new ArrayList<>();
        for (Payment payment : payments) {
            if (payment.getPaymentStatus() == status) {
                paymentsByPaymentStatus.add(payment);
            }

        }
        return paymentsByPaymentStatus;
    }

}

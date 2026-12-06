package org.codeArmy.service;

import org.codeArmy.entity.Order;
import org.codeArmy.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    private OrderRepository orderRepository;
    private PaymentAuditService paymentAuditService;

    public OrderService(OrderRepository orderRepository, PaymentAuditService paymentAuditService) {
        this.orderRepository = orderRepository;
        this.paymentAuditService = paymentAuditService;
    }

    public Order createOrder(Order order){
        return orderRepository.save(order);

    }

    @Transactional
    public void placeOrder(Order order){
        orderRepository.save(order);
        paymentAuditService.audit(order);
    }
}

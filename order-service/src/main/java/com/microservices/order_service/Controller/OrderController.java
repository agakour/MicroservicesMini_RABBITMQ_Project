package com.microservices.order_service.Controller;

import com.microservices.order_service.Dto.Order;
import com.microservices.order_service.Dto.OrderEvent;
import com.microservices.order_service.Producer.OrderProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class OrderController {

    private final OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    @PostMapping("/orders")
    public String placeOrder(@RequestBody Order order) {
        order.setOrderId(java.util.UUID.randomUUID().toString());
        OrderEvent orderEvent = new OrderEvent("Order Placed", "Order has been placed successfully", order);
        orderProducer.sendOrder(orderEvent);
        return "Order placed successfully with ID: " + order.getOrderId();
    }

}

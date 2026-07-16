package com.ecommerce.notification;

import com.ecommerce.notification.payload.OrderCreatedEvent;
import com.ecommerce.notification.payload.OrderStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.function.Consumer;

@Service
@Slf4j
public class OrderEventConsumer {

//    @RabbitListener(queues = "${rabbitmq.queue.name}")  //Whenever you want to listen to a particular Queue, we will make use of this annotation.
//    public void handleOrderEvent(OrderCreatedEvent event) {
//
//        System.out.println("Received Order Event: " + event);
//        long orderId = event.getOrderId();   //It should match the key we have mentioned earlier in order service.
//        OrderStatus orderStatus = event.getStatus();
//
//        System.out.println("Order ID: " + orderId);
//        System.out.println("Order Status: " + orderStatus);
//
//        // Update Database
//        // Send Notification
//        // Send Emails
//        // Generate Invoice
//        // Send Seller Notification
//
//    }

    @Bean
    public Consumer<OrderCreatedEvent> orderCreated() {
        return event -> {
            log.info("Received order created event for order: {}", event.getOrderId());
            log.info("Received order created event for user id: {}", event.getUserId());
        };
    }

}

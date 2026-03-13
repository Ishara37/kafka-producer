package com.kafka.producer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderProducer producer;

    public OrderController(OrderProducer producer) {
        this.producer = producer;
    }

    //METHOD
    //localhost:8080/orders?order=I love apache kafka
    @GetMapping
    public String createOrder(@RequestParam String order) {
        producer.sendMessage(order);
        return "Order sent to Kafka";
    }
}
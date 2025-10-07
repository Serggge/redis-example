package ru.serggge.redis_example.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.serggge.redis_example.entity.Order;
import ru.serggge.redis_example.entity.User;
import ru.serggge.redis_example.repository.OrderRepository;

import java.util.Optional;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderRepository orderRepository;

    @PostMapping
    public Order create(@RequestBody Order order) {
        return orderRepository.save(order);
    }

    @GetMapping("/{id}")
    public Optional<Order> find(@PathVariable("id") Long orderId) {
        return orderRepository.findById(orderId);
    }

}

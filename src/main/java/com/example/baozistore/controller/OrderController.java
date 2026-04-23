package com.example.baozistore.controller;

import com.example.baozistore.model.Order;
import com.example.baozistore.repository.OrderRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderRepository repository;

    public OrderController(OrderRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Order save(@RequestBody Order order) { return repository.save(order); }

    @GetMapping
    public List<Order> findAll() { return repository.findAll(); }

    @GetMapping("{id}")
    public Order findById(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found"));
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable Long id) { repository.deleteById(id);}

    @PutMapping("{id}")
    public Order update(@PathVariable Long id, @RequestBody Order newOrder) {
        Order order = findById(id);
        order.setClientId(newOrder.getClientId());
        order.setProductId(newOrder.getProductId());
        order.setAmount(newOrder.getAmount());
        return repository.save(order);
    }

}

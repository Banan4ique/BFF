package ru.netology.OrderApplication.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.Order;
import ru.netology.OrderApplication.Service.OrderService;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service = new OrderService();

    @GetMapping("/by-user/{user}")
    public List<Order> getUserById(@PathVariable int user) {
        return service.getByUserId(user);
    }
}

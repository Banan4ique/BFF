package ru.netology.BFFApplication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import ru.netology.BFFApplication.DTO.UserWithOrders;
import ru.netology.Order;
import ru.netology.User;

import java.util.List;

@RestController
@RequestMapping("/api/site-bff")
public class BFFController {

    @Autowired
    private RestTemplate restTemplate;

    private final String  userServiceUri = "http://localhost:8081/api/users/";
    private final String  orderServiceUri = "http://localhost:8082/api/orders/by-user/";

    @GetMapping("/user/{userId}")
    public UserWithOrders getInfoByUserID(@PathVariable int userId) {
        User user = restTemplate.getForObject(userServiceUri + userId, User.class);
        List<Order> orders = restTemplate.getForObject(orderServiceUri + userId, List.class);
        return new UserWithOrders(user, orders);
    }
}

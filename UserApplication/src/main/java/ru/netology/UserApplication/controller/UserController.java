package ru.netology.UserApplication.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.User;
import ru.netology.UserApplication.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service = new UserService();

    @GetMapping("/{userId}")
    public User getUserById(@PathVariable int userId) {
        return service.getById(userId);
    }
}

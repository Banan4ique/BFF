package ru.netology.UserApplication.service;

import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;
import ru.netology.User;
import ru.netology.UserApplication.repository.UserRepository;

@Service
@NoArgsConstructor
public class UserService {

    private final UserRepository repository = new UserRepository();

    public User getById(int id) {
        for (User user : repository.getUsers()) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null;
    }
}

package ru.netology.UserApplication.repository;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Repository;
import ru.netology.User;

import java.util.List;

@Repository
public class UserRepository {

    @Getter
    @Setter
    private List<User> users;

    public UserRepository() {
        User user1 = new User(1, "Иванов Иван Иванович", "Москва",
                "+79771234567", "ivanov@mail.ru");
        User user2 = new User(2, "Петров Петр Петрович", "Санкт-Петербург",
                "+79051234567", "petrov@yandex.ru");
        users = List.of(user1, user2);
    }
}

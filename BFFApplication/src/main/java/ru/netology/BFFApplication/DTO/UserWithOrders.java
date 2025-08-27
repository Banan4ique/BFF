package ru.netology.BFFApplication.DTO;

import jdk.jfr.DataAmount;
import lombok.Getter;
import ru.netology.Order;
import ru.netology.User;

import java.util.List;

@DataAmount
@Getter
public class UserWithOrders {

    private final User user;
    private final List<Order> orders;

    public UserWithOrders(User user, List<Order> orders) {
        this.user = user;
        this.orders = orders;
    }
}

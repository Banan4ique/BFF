package ru.netology.OrderApplication.repository;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Repository;
import ru.netology.Order;

import java.util.List;

@Repository
public class OrderRepository {
    @Getter
    @Setter
    private List<Order> orders;

    public OrderRepository() {
        Order order1 = new Order(1, 1, 500, "руб.", List.of("Бананы", "Арбуз", "Чай"));
        Order order2 = new Order(2, 1, 1000, "руб.", List.of("Книга"));
        Order order3 = new Order(3, 2, 1500, "руб.", List.of("Книга", "Блокнот"));

        orders = List.of(order1, order2, order3);
    }
}

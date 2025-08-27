package ru.netology.OrderApplication.Service;

import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;
import ru.netology.Order;
import ru.netology.OrderApplication.repository.OrderRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@NoArgsConstructor
public class OrderService {
    private final OrderRepository repository = new OrderRepository();

    public List<Order> getByUserId(int userId) {
        List<Order> orders = new ArrayList<>();
        for (Order order : repository.getOrders()) {
            if (order.getUserId() == userId) {
                orders.add(order);
            }
        }
        return orders;
    }
}

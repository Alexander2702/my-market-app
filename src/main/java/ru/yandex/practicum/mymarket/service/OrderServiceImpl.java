package ru.yandex.practicum.mymarket.service;

import org.springframework.stereotype.Service;
import ru.yandex.practicum.mymarket.dto.OrderDto;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Override
    public long createOrderFromCart() {
        return 0;
    }

    @Override
    public List<OrderDto> getAllOrders() {
        return List.of();
    }

    @Override
    public OrderDto getOrderById(long id) {
        return null;
    }
}

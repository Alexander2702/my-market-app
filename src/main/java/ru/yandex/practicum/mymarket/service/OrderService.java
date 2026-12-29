package ru.yandex.practicum.mymarket.service;

import ru.yandex.practicum.mymarket.dto.OrderDto;

import java.util.List;

/**
 * Контракт сервиса для оформления и просмотра заказов.
 */
public interface OrderService {

    long createOrderFromCart();

    List<OrderDto> getAllOrders();

    OrderDto getOrderById(long id);
}

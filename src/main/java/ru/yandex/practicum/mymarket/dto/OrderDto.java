package ru.yandex.practicum.mymarket.dto;

import java.util.List;
/**
 * DTO заказа для отображения на страницах /orders и /orders/{id}.
 */
public record OrderDto(
        long id,
        List<ItemDto> items,
        long totalSum
) {
}

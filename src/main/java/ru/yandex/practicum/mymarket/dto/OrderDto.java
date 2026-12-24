package ru.yandex.practicum.mymarket.dto;

import lombok.Builder;

import java.util.List;
/**
 * DTO заказа для отображения на страницах /orders и /orders/{id}.
 */
@Builder
public record OrderDto(
        long id,
        List<ItemDto> items,
        long totalSum
) {
}

package ru.yandex.practicum.mymarket.mapper;

import org.springframework.stereotype.Component;
import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.dto.OrderDto;
import ru.yandex.practicum.mymarket.entity.OrderItem;
import ru.yandex.practicum.mymarket.entity.Order;

import java.util.List;

@Component
public class OrderMapper {
    /**
     * Собирает OrderDto из сущности заказа (включая вложенный список OrderItem).
     */
    public OrderDto toDto(Order order) {
        List<ItemDto> itemDtos = order.getItems().stream()
                .map(this::toOrderItemDto)
                .toList();

        return OrderDto.builder()
                .id(order.getId())
                .items(itemDtos)
                .totalSum(order.getTotalSum())
                .build();
    }

    private ItemDto toOrderItemDto(OrderItem item) {
        return ItemDto.builder()
                .id(item.getItemId())
                .title(item.getTitle())
                .price(item.getPrice())
                .count(item.getCount())
                .build();
    }
}

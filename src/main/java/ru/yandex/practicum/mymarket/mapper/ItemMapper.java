package ru.yandex.practicum.mymarket.mapper;

import org.springframework.stereotype.Component;
import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.entity.Item;

/**
 * Маппер для преобразования сущности Item и количества в корзине в ItemDto.
 */
@Component
public class ItemMapper {
    /**
     * Собирает ItemDto из сущности товара и его количества в корзине.
     */
    public ItemDto toDto(Item item, int count) {
        return ItemDto.builder()
                .id(item.getId())
                .title(item.getTitle())
                .description(item.getDescription())
                .imgPath(item.getImgPath())
                .price(item.getPrice())
                .count(count)
                .build();
    }
}

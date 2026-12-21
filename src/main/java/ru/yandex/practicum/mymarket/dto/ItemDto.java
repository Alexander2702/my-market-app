package ru.yandex.practicum.mymarket.dto;

import lombok.Builder;

/**
 * DTO товара для отображения на витрине, в карточке товара, в корзине и в составе заказа.
 */
@Builder
public record ItemDto(
        long id,
        String title,
        String description,
        String imgPath,
        long price,
        int count
) {
    /**
     * Создает объект-заглушку с id = -1 для заполнения пустых ячеек в строке из 3 товаров на витрине.
     */
    public static ItemDto emptyPlaceholder() {
        return ItemDto.builder()
                .id(-1L)
                .title("")
                .description("")
                .imgPath("")
                .price(0L)
                .count(0)
                .build();
    }
}

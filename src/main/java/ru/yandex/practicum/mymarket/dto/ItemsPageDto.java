package ru.yandex.practicum.mymarket.dto;

import lombok.Builder;

import java.util.List;
/**
 * Результат выборки витрины
 */
@Builder
public record ItemsPageDto(
        List<List<ItemDto>> itemsGrid,
        PagingDto paging
) {
}

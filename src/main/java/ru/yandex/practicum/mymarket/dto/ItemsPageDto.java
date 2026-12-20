package ru.yandex.practicum.mymarket.dto;

import java.util.List;
/**
 * Результат выборки витрины
 */
public record ItemsPageDto(
        List<List<ItemDto>> itemsGrid,
        PagingDto paging
) {
}

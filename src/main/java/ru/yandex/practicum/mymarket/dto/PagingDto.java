package ru.yandex.practicum.mymarket.dto;

import lombok.Builder;

/**
 * DTO параметров пагинации для шаблона items.html.
 */
@Builder
public record PagingDto(
        int pageSize,
        int pageNumber,
        boolean hasPrevious,
        boolean hasNext
) {
}

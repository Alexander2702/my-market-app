package ru.yandex.practicum.mymarket.dto;
/**
 * DTO параметров пагинации для шаблона items.html.
 */
public record PagingDto(
        int pageSize,
        int pageNumber,
        boolean hasPrevious,
        boolean hasNext
) {
}

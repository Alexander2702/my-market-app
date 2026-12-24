package ru.yandex.practicum.mymarket.service;

import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.dto.ItemsPageDto;
import ru.yandex.practicum.mymarket.model.item.SortType;

/**
 * Контракт сервиса для работы с каталогом товаров и витриной.
 */
public interface ItemService {
    ItemsPageDto getItemsPage(String search, SortType sort, int pageNumber, int pageSize);

    ItemDto getItemById(long id);
}

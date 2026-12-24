package ru.yandex.practicum.mymarket.model.item;

/**
 * Способы сортировки товаров на витрине.
 */
public enum SortType {
    NO,     // Без сортировки (по умолчанию, сортируем по id)
    ALPHA,  // По названию (алфавитный порядок)
    PRICE   // По цене (по возрастанию)
}

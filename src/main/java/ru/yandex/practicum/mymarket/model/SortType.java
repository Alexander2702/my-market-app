package ru.yandex.practicum.mymarket.model;

/**
 * Способы сортировки товаров на витрине.
 */
public enum SortType {
    NO,     // Без сортировки (по умолчанию, сортируем по id)
    ALPHA,  // По названию (алфавитный порядок)
    PRICE   // По цене (по возрастанию)
}

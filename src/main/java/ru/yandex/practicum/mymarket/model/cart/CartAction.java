package ru.yandex.practicum.mymarket.model.cart;

/**
 * Действия изменения количества товара в корзине.
 */
public enum CartAction {
    PLUS,   // Увеличить количество на 1
    MINUS,  // Уменьшить количество на 1 (если станет 0 — удалить из корзины)
    DELETE  // Полностью удалить позицию из корзины
}

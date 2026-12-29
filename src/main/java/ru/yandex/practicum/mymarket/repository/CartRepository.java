package ru.yandex.practicum.mymarket.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.yandex.practicum.mymarket.entity.CartItem;

import java.util.List;

/**
 * Для работы с корзиной (таблица cart_items).
 */
public interface CartRepository extends JpaRepository<CartItem, Long> {
    /**
     * Возвращает все позиции корзины по возрастанию ID товара вместе с сущностью Item.
     */
    @EntityGraph(attributePaths = "item")
    List<CartItem> findAllByOrderByItemIdAsc();
}

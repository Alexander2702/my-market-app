package ru.yandex.practicum.mymarket.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.yandex.practicum.mymarket.entity.Order;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {
    /**
     * Загружает все заказы по возрастанию ID вместе с позициями заказа одним JOIN-запросом.
     */
    @EntityGraph(attributePaths = "items")
    List<Order> findAllByOrderByIdAsc();

    /**
     * Загружает конкретный заказ по ID вместе с его позициями.
     */
    @EntityGraph(attributePaths = "items")
    Optional<Order> findWithItemsById(long id);
}

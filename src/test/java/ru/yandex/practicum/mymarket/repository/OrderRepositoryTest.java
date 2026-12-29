package ru.yandex.practicum.mymarket.repository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import ru.yandex.practicum.mymarket.entity.Order;
import ru.yandex.practicum.mymarket.entity.OrderItem;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
/**
 * Тесты для OrderRepository (каскадное сохранение заказа с позициями и чтение с @EntityGraph).
 */
public class OrderRepositoryTest extends BaseDataJpaTest {
    @Autowired
    private OrderRepository orderRepository;


    @Test
    void saveAndFindWithItemsById_shouldPersistOrderAndOrderItemsCascade() {
        Order order = Order.builder()
                .totalSum(6500L)
                .build();

        OrderItem item1 = OrderItem.builder()
                .order(order)
                .itemId(1L)
                .title("Мяч")
                .price(2500L)
                .count(1)
                .build();

        OrderItem item2 = OrderItem.builder()
                .order(order)
                .itemId(2L)
                .title("Книга")
                .price(2000L)
                .count(2)
                .build();

        order.setItems(List.of(item1, item2));

        Order saved = orderRepository.save(order);
        assertThat(saved.getId()).isNotNull();

        Optional<Order> loaded = orderRepository.findWithItemsById(saved.getId());
        assertThat(loaded).isPresent();
        assertThat(loaded.get().getTotalSum()).isEqualTo(6500L);
        assertThat(loaded.get().getItems()).hasSize(2);
    }
}

package ru.yandex.practicum.mymarket.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import ru.yandex.practicum.mymarket.entity.CartItem;
import ru.yandex.practicum.mymarket.entity.Item;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
/**
 * Тесты для CartRepository (сохранение, чтение с @EntityGraph и удаление позиций корзины).
 */
public class CartRepositoryTest extends BaseDataJpaTest {
    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Test
    void findAllByOrderByItemIdAsc_shouldLoadCartItemsWithAssociatedItem() {
        List<Item> items = itemRepository.findAll();
        Item first = items.get(0);
        Item second = items.get(1);

        cartRepository.save(CartItem.builder().item(second).count(1).build());
        cartRepository.save(CartItem.builder().item(first).count(3).build());

        List<CartItem> cartItems = cartRepository.findAllByOrderByItemIdAsc();

        assertThat(cartItems).hasSize(2);
        assertThat(cartItems.get(0).getItemId()).isEqualTo(first.getId());
        assertThat(cartItems.get(0).getCount()).isEqualTo(3);
        assertThat(cartItems.get(0).getItem().getTitle()).isEqualTo(first.getTitle());
        assertThat(cartItems.get(1).getItemId()).isEqualTo(second.getId());
    }

    @Test
    void deleteAllById_shouldRemoveOnlyPurchasedItemsAndKeepNewlyAdded() {
        List<Item> items = itemRepository.findAll();
        Item itemInOrder1 = items.get(0);
        Item itemInOrder2 = items.get(1);
        Item newItemAddedInParallel = items.get(2);

        cartRepository.save(CartItem.builder().item(itemInOrder1).count(2).build());
        cartRepository.save(CartItem.builder().item(itemInOrder2).count(1).build());
        cartRepository.save(CartItem.builder().item(newItemAddedInParallel).count(3).build());

        // Удаляем только те позиции, которые вошли в заказ
        cartRepository.deleteAllById(List.of(itemInOrder1.getId(), itemInOrder2.getId()));

        // Новый товар, добавленный параллельно, должен остаться в корзине
        List<CartItem> remaining = cartRepository.findAllByOrderByItemIdAsc();
        assertThat(remaining).hasSize(1);
        assertThat(remaining.getFirst().getItemId()).isEqualTo(newItemAddedInParallel.getId());
        assertThat(remaining.getFirst().getCount()).isEqualTo(3);
    }

}

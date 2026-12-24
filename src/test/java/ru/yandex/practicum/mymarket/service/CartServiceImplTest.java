package ru.yandex.practicum.mymarket.service;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.model.cart.CartAction;
import ru.yandex.practicum.mymarket.entity.CartItem;
import ru.yandex.practicum.mymarket.entity.Item;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Тесты бизнес-логики корзины покупателя (CartServiceImpl).
 */
public class CartServiceImplTest extends BaseServiceUnitTest {

    @Test
    void updateItemCount_plusWhenNotInCart_shouldCreateNewCartItem() {
        Item item = createTestItem(1L, "Кружка", 850L);
        when(cartRepository.findById(1L)).thenReturn(Optional.empty());
        when(itemRepository.findById(1L)).thenReturn(Optional.of(item));

        cartService.updateItemCount(1L, CartAction.PLUS);

        verify(cartRepository).save(argThat(ci -> ci.getItem().equals(item) && ci.getCount() == 1));
    }

    @Test
    void updateItemCount_plusWhenAlreadyInCart_shouldIncrementCount() {
        Item item = createTestItem(1L, "Кружка", 850L);
        CartItem existing = CartItem.builder().itemId(1L).item(item).count(2).build();
        when(cartRepository.findById(1L)).thenReturn(Optional.of(existing));

        cartService.updateItemCount(1L, CartAction.PLUS);

        verify(cartRepository).save(argThat(ci -> ci.getCount() == 3));
    }

    @Test
    void updateItemCount_minusWhenCountIsOne_shouldDeleteFromCart() {
        CartItem existing = CartItem.builder().itemId(1L).count(1).build();
        when(cartRepository.findById(1L)).thenReturn(Optional.of(existing));

        cartService.updateItemCount(1L, CartAction.MINUS);

        verify(cartRepository).delete(existing);
    }

    @Test
    void updateItemCount_delete_shouldDeleteById() {
        cartService.updateItemCount(1L, CartAction.DELETE);

        verify(cartRepository).deleteById(1L);
    }

    @Test
    void getCartItemsAndCalculateTotal_shouldMapItemsAndSumPrices() {
        Item item1 = createTestItem(1L, "Мяч", 2500L);
        Item item2 = createTestItem(2L, "Книга", 1000L);

        when(cartRepository.findAllByOrderByItemIdAsc()).thenReturn(List.of(
                CartItem.builder().itemId(1L).item(item1).count(2).build(),
                CartItem.builder().itemId(2L).item(item2).count(3).build()
        ));

        List<ItemDto> cartItems = cartService.getCartItems();
        long total = cartService.calculateTotal(cartItems);

        assertThat(cartItems).hasSize(2);
        assertThat(total).isEqualTo(8000L);
    }

}

package ru.yandex.practicum.mymarket.service;

import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.model.cart.CartAction;

import java.util.List;
/**
 * Контракт сервиса для управления корзиной покупателя.
 */
public interface CartService {


    void updateItemCount(long itemId, CartAction action);

    List<ItemDto> getCartItems();

    long calculateTotal(List<ItemDto> items);
}

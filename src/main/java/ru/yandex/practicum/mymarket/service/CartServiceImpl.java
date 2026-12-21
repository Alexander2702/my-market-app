package ru.yandex.practicum.mymarket.service;

import org.springframework.stereotype.Service;
import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.enam.CartAction;

import java.util.List;

@Service
public class CartServiceImpl implements CartService{
    @Override
    public void updateItemCount(long itemId, CartAction action) {

    }

    @Override
    public List<ItemDto> getCartItems() {
        return List.of();
    }

    @Override
    public long calculateTotal(List<ItemDto> items) {
        return 0;
    }
}

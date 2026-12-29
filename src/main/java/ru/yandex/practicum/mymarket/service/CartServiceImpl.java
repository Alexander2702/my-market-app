package ru.yandex.practicum.mymarket.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.model.cart.CartAction;
import ru.yandex.practicum.mymarket.entity.CartItem;
import ru.yandex.practicum.mymarket.entity.Item;
import ru.yandex.practicum.mymarket.mapper.ItemMapper;
import ru.yandex.practicum.mymarket.repository.CartRepository;
import ru.yandex.practicum.mymarket.repository.ItemRepository;

import java.util.List;

@Service
public class CartServiceImpl implements CartService{
    private final CartRepository cartRepository;
    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    public CartServiceImpl(CartRepository cartRepository, ItemRepository itemRepository, ItemMapper itemMapper) {
        this.cartRepository = cartRepository;
        this.itemRepository = itemRepository;
        this.itemMapper = itemMapper;
    }

    /**
     * Изменяет количество товара в корзине в зависимости от действия (PLUS, MINUS, DELETE).
     */
    @Override
    @Transactional
    public void updateItemCount(long itemId, CartAction action) {
        switch (action) {
            case PLUS -> {
                CartItem cartItem = cartRepository.findById(itemId).orElse(null);
                if (cartItem != null) {
                    cartItem.setCount(cartItem.getCount() + 1);
                    cartRepository.save(cartItem);
                } else {
                    Item item = itemRepository.findById(itemId)
                            .orElseThrow(() -> new ResponseStatusException(
                                    HttpStatus.NOT_FOUND,
                                    "Товар с id=" + itemId + " не найден"
                            ));
                    cartRepository.save(CartItem.builder()
                            .item(item)
                            .count(1)
                            .build());
                }
            }
            case MINUS -> cartRepository.findById(itemId).ifPresent(cartItem -> {
                int newCount = cartItem.getCount() - 1;
                if (newCount > 0) {
                    cartItem.setCount(newCount);
                    cartRepository.save(cartItem);
                } else {
                    cartRepository.delete(cartItem);
                }
            });
            case DELETE -> cartRepository.deleteById(itemId);
        }
    }

    /**
     * Возвращает список всех товаров в корзине, преобразованных в ItemDto через ItemMapper.
     */
    @Override
    @Transactional(readOnly = true)
    public List<ItemDto> getCartItems() {
        return cartRepository.findAllByOrderByItemIdAsc().stream()
                .map(cartItem -> itemMapper.toDto(cartItem.getItem(), cartItem.getCount()))
                .toList();
    }

    /**
     * Вычисляет общую стоимость всех позиций в корзине.
     */
    @Override
    public long calculateTotal(List<ItemDto> items) {
        return items.stream()
                .mapToLong(item -> item.price() * item.count())
                .sum();
    }
}

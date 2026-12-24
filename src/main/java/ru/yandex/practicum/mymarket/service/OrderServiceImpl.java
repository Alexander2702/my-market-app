package ru.yandex.practicum.mymarket.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.dto.OrderDto;
import ru.yandex.practicum.mymarket.entity.Order;
import ru.yandex.practicum.mymarket.entity.OrderItem;
import ru.yandex.practicum.mymarket.mapper.OrderMapper;
import ru.yandex.practicum.mymarket.repository.CartRepository;
import ru.yandex.practicum.mymarket.repository.OrderRepository;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {
    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;
    private final CartService cartService;
    private final OrderMapper orderMapper;

    public OrderServiceImpl(
            CartRepository cartRepository,
            OrderRepository orderRepository,
            CartService cartService,
            OrderMapper orderMapper
    ) {
        this.cartRepository = cartRepository;
        this.orderRepository = orderRepository;
        this.cartService = cartService;
        this.orderMapper = orderMapper;
    }

    /**
     * Оформляет новый заказ из товаров текущей корзины в рамках единой транзакции
     * и очищает корзину после сохранения.
     */
    @Override
    @Transactional
    public long createOrderFromCart() {
        List<ItemDto> cartItems = cartService.getCartItems();
        if (cartItems.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Нельзя оформить заказ с пустой корзиной");
        }

        long totalSum = cartService.calculateTotal(cartItems);
        Order order = Order.builder()
                .totalSum(totalSum)
                .build();

        List<OrderItem> orderItems = cartItems.stream()
                .map(item -> OrderItem.builder()
                        .order(order)
                        .itemId(item.id())
                        .title(item.title())
                        .price(item.price())
                        .count(item.count())
                        .build())
                .toList();

        order.setItems(orderItems);

        // Каскадно сохраняем Order и все вложенные OrderItem одной операцией
        Order savedOrder = orderRepository.save(order);

        // Собираем ID только тех позиций, которые вошли в заказ
        List<Long> purchasedItemIds = cartItems.stream()
                .map(ItemDto::id)
                .toList();

        // Удаляем из корзины только оформленные позиции
        cartRepository.deleteAllById(purchasedItemIds);

        return savedOrder.getId();
    }

    /**
     * Возвращает список всех заказов вместе с их позициями.
     */
    @Override
    @Transactional(readOnly = true)
    public List<OrderDto> getAllOrders() {
        return orderRepository.findAllByOrderByIdAsc().stream()
                .map(orderMapper::toDto)
                .toList();
    }

    /**
     * Возвращает конкретный заказ по ID или выбрасывает 404 Not Found.
     */
    @Override
    @Transactional(readOnly = true)
    public OrderDto getOrderById(long id) {
        Order order = orderRepository.findWithItemsById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Заказ с id=" + id + " не найден"
                ));

        return orderMapper.toDto(order);
    }
}

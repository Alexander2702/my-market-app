package ru.yandex.practicum.mymarket.service;

import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;
import ru.yandex.practicum.mymarket.dto.OrderDto;
import ru.yandex.practicum.mymarket.entity.CartItem;
import ru.yandex.practicum.mymarket.entity.Item;
import ru.yandex.practicum.mymarket.entity.Order;
import ru.yandex.practicum.mymarket.entity.OrderItem;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Тесты бизнес-логики оформления и просмотра заказов (OrderServiceImpl).
 */
public class OrderServiceImplTest extends BaseServiceUnitTest{

    @Test
    void createOrderFromCart_shouldSaveOrderWithItemsAndClearCart() {
        Item item = createTestItem(1L, "Мяч", 2500L);
        CartItem cartItem = CartItem.builder().itemId(1L).item(item).count(2).build();

        // OrderServiceImpl вызывает настоящий CartServiceImpl, который берет данные из замоканного cartRepository
        when(cartRepository.findAllByOrderByItemIdAsc()).thenReturn(List.of(cartItem));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> {
            Order o = invocation.getArgument(0);
            o.setId(10L);
            return o;
        });

        long createdId = orderService.createOrderFromCart();

        assertThat(createdId).isEqualTo(10L);
        verify(orderRepository).save(argThat(order ->
                order.getTotalSum() == 5000L
                        && order.getItems().size() == 1
                        && order.getItems().getFirst().getTitle().equals("Мяч")
        ));

        verify(cartRepository).deleteAllById(List.of(1L));
    }

    @Test
    void createOrderFromCart_whenCartIsEmpty_shouldThrowBadRequest() {
        when(cartRepository.findAllByOrderByItemIdAsc()).thenReturn(List.of());

        assertThatThrownBy(() -> orderService.createOrderFromCart())
                .isInstanceOf(ResponseStatusException.class);
    }

    @Test
    void getOrderById_shouldReturnMappedOrderDto() {
        Order order = Order.builder().id(5L).totalSum(3000L).build();
        order.setItems(List.of(
                OrderItem.builder().id(1L).order(order).itemId(2L).title("Книга").price(1500L).count(2).build()
        ));
        when(orderRepository.findWithItemsById(5L)).thenReturn(Optional.of(order));

        OrderDto dto = orderService.getOrderById(5L);

        assertThat(dto.id()).isEqualTo(5L);
        assertThat(dto.totalSum()).isEqualTo(3000L);
        assertThat(dto.items()).hasSize(1);
    }
}

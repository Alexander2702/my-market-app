package ru.yandex.practicum.mymarket.controller;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.dto.OrderDto;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Тесты для OrderController (/orders, /orders/{id}, /buy).
 */
public class OrderControllerTest extends BaseWebMvcTest {
    @Test
    void getOrders_shouldRenderOrdersTemplateWithOrdersList() throws Exception {
        List<OrderDto> orders = List.of(
                OrderDto.builder()
                        .id(1L)
                        .items(List.of(createTestItemDto(1L, "Мяч", 2500L, 1)))
                        .totalSum(2500L)
                        .build()
        );
        when(orderService.getAllOrders()).thenReturn(orders);

        mockMvc.perform(get("/orders"))
                .andExpect(status().isOk())
                .andExpect(view().name("orders"))
                .andExpect(model().attribute("orders", orders));
    }

    @Test
    void getOrderById_shouldRenderOrderTemplateWithNewOrderFlag() throws Exception {
        OrderDto order = OrderDto.builder()
                .id(5L)
                .items(List.of(createTestItemDto(1L, "Мяч", 2500L, 2)))
                .totalSum(5000L)
                .build();
        when(orderService.getOrderById(5L)).thenReturn(order);

        mockMvc.perform(get("/orders/5").param("newOrder", "true"))
                .andExpect(status().isOk())
                .andExpect(view().name("order"))
                .andExpect(model().attribute("order", order))
                .andExpect(model().attribute("newOrder", true));
    }

    @Test
    void postBuy_shouldCreateOrderAndRedirectToOrderPage() throws Exception {
        when(orderService.createOrderFromCart()).thenReturn(5L);

        mockMvc.perform(post("/buy"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/orders/5?newOrder=true"));
    }
}

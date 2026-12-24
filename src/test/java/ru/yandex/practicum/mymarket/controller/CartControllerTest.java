package ru.yandex.practicum.mymarket.controller;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.model.cart.CartAction;

import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Тесты для CartController (/cart/items).
 */
public class CartControllerTest extends BaseWebMvcTest {
    @Test
    void getCartItems_shouldRenderCartTemplateWithItemsAndTotal() throws Exception {
        List<ItemDto> items = List.of(createTestItemDto(1L, "Мяч", 2500L, 2));
        when(cartService.getCartItems()).thenReturn(items);
        when(cartService.calculateTotal(items)).thenReturn(5000L);

        mockMvc.perform(get("/cart/items"))
                .andExpect(status().isOk())
                .andExpect(view().name("cart"))
                .andExpect(model().attribute("items", items))
                .andExpect(model().attribute("total", 5000L));
    }

    @Test
    void postCartItems_shouldUpdateCountAndRenderCartTemplate() throws Exception {
        List<ItemDto> updatedItems = List.of();
        when(cartService.getCartItems()).thenReturn(updatedItems);
        when(cartService.calculateTotal(updatedItems)).thenReturn(0L);

        mockMvc.perform(post("/cart/items")
                        .param("id", "1")
                        .param("action", "DELETE"))
                .andExpect(status().isOk())
                .andExpect(view().name("cart"))
                .andExpect(model().attribute("items", updatedItems))
                .andExpect(model().attribute("total", 0L));

        verify(cartService).updateItemCount(1L, CartAction.DELETE);
    }
}

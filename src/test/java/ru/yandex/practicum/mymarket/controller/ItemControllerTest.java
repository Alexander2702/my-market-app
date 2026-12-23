package ru.yandex.practicum.mymarket.controller;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.dto.ItemsPageDto;
import ru.yandex.practicum.mymarket.dto.PagingDto;
import ru.yandex.practicum.mymarket.enam.CartAction;
import ru.yandex.practicum.mymarket.enam.SortType;

import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Тесты для ItemController (/, /items, /items/{id}).
 */
public class ItemControllerTest extends BaseWebMvcTest {

    @Test
    void getRootAndItems_shouldRenderItemsTemplateWithModelAttributes() throws Exception {
        ItemDto item = createTestItemDto(1L, "Мяч", 2500L, 1);
        PagingDto paging = PagingDto.builder()
                .pageSize(5)
                .pageNumber(1)
                .hasPrevious(false)
                .hasNext(true)
                .build();
        ItemsPageDto pageDto = ItemsPageDto.builder()
                .itemsGrid(List.of(List.of(item, ItemDto.emptyPlaceholder(), ItemDto.emptyPlaceholder())))
                .paging(paging)
                .build();

        when(itemService.getItemsPage("", SortType.NO, 1, 5)).thenReturn(pageDto);

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("items"))
                .andExpect(model().attribute("items", pageDto.itemsGrid()))
                .andExpect(model().attribute("search", ""))
                .andExpect(model().attribute("sort", "NO"))
                .andExpect(model().attribute("paging", paging));

        mockMvc.perform(get("/items"))
                .andExpect(status().isOk())
                .andExpect(view().name("items"));
    }

    @Test
    void postItems_shouldUpdateCartAndRedirectPreservingParams() throws Exception {
        mockMvc.perform(post("/items")
                        .param("id", "1")
                        .param("search", "мяч")
                        .param("sort", "PRICE")
                        .param("pageNumber", "2")
                        .param("pageSize", "10")
                        .param("action", "PLUS"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/items?search=%D0%BC%D1%8F%D1%87&sort=PRICE&pageNumber=2&pageSize=10"));

        verify(cartService).updateItemCount(1L, CartAction.PLUS);
    }

    @Test
    void getItemById_shouldRenderItemTemplate() throws Exception {
        ItemDto item = createTestItemDto(1L, "Мяч", 2500L, 2);
        when(itemService.getItemById(1L)).thenReturn(item);

        mockMvc.perform(get("/items/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("item"))
                .andExpect(model().attribute("item", item));
    }

    @Test
    void postItemById_shouldUpdateCountAndRenderItemTemplate() throws Exception {
        ItemDto updatedItem = createTestItemDto(1L, "Мяч", 2500L, 3);
        when(itemService.getItemById(1L)).thenReturn(updatedItem);

        mockMvc.perform(post("/items/1").param("action", "PLUS"))
                .andExpect(status().isOk())
                .andExpect(view().name("item"))
                .andExpect(model().attribute("item", updatedItem));

        verify(cartService).updateItemCount(1L, CartAction.PLUS);
    }
}

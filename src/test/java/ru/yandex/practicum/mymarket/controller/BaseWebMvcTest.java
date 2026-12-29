package ru.yandex.practicum.mymarket.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.service.CartService;
import ru.yandex.practicum.mymarket.service.ItemService;
import ru.yandex.practicum.mymarket.service.OrderService;

/**
 * Базовый класс для MVC-тестов контроллеров.
 */
@WebMvcTest
public class BaseWebMvcTest {
    @Autowired
    protected MockMvc mockMvc;

    @MockitoBean
    protected ItemService itemService;

    @MockitoBean
    protected CartService cartService;

    @MockitoBean
    protected OrderService orderService;

    protected ItemDto createTestItemDto(long id, String title, long price, int count) {
        return ItemDto.builder()
                .id(id)
                .title(title)
                .description("Описание " + title)
                .imgPath("images/ball.jpg")
                .price(price)
                .count(count)
                .build();
    }
}

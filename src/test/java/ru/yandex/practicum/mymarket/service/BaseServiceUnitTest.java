package ru.yandex.practicum.mymarket.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import ru.yandex.practicum.mymarket.entity.Item;
import ru.yandex.practicum.mymarket.repository.CartRepository;
import ru.yandex.practicum.mymarket.repository.ItemRepository;
import ru.yandex.practicum.mymarket.repository.OrderRepository;

/**
 * Базовый класс для модульных тестов сервисного слоя.
 * Содержит общую настройку Mockito, стандартные моки репозиториев, мапперы и фабрики тестовых сущностей.
 */
@SpringBootTest
public abstract class BaseServiceUnitTest {
    @MockitoBean
    protected ItemRepository itemRepository;

    @MockitoBean
    protected CartRepository cartRepository;

    @MockitoBean
    protected OrderRepository orderRepository;

    @Autowired
    protected ItemService itemService;

    @Autowired
    protected CartService cartService;

    @Autowired
    protected OrderService orderService;

    protected Item createTestItem(long id, String title, long price) {
        return Item.builder()
                .id(id)
                .title(title)
                .description("Описание " + title)
                .imgPath("images/item-" + id + ".jpg")
                .price(price)
                .build();
    }
}

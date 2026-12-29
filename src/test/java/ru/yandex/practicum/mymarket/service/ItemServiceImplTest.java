package ru.yandex.practicum.mymarket.service;

import org.junit.jupiter.api.Test;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import ru.yandex.practicum.mymarket.dto.ItemsPageDto;
import ru.yandex.practicum.mymarket.model.item.SortType;
import ru.yandex.practicum.mymarket.entity.CartItem;
import org.springframework.data.domain.Pageable;
import org.springframework.web.server.ResponseStatusException;
import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.entity.Item;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Тесты бизнес-логики витрины и карточки товара (ItemServiceImpl).
 */
public class ItemServiceImplTest extends BaseServiceUnitTest {
    @Test
    void getItemsPage_shouldSplitItemsIntoRowsOfThreeWithPlaceholders() {
        List<Item> items = List.of(
                createTestItem(1L, "Товар 1", 100L),
                createTestItem(2L, "Товар 2", 200L),
                createTestItem(3L, "Товар 3", 300L),
                createTestItem(4L, "Товар 4", 400L)
        );

        when(itemRepository.findAll(any(Pageable.class)))
                .thenReturn(new PageImpl<>(items, PageRequest.of(0, 5), 6));
        when(cartRepository.findAll()).thenReturn(List.of(
                CartItem.builder().itemId(2L).count(3).build()
        ));

        ItemsPageDto page = itemService.getItemsPage("", SortType.NO, 1, 5);

        // 4 товара разбиваются на 2 строки по 3 ячейки (во второй строке 2 заглушки с id = -1)
        assertThat(page.itemsGrid()).hasSize(2);
        assertThat(page.itemsGrid().get(0)).hasSize(3);
        assertThat(page.itemsGrid().get(0).get(1).count()).isEqualTo(3);

        assertThat(page.itemsGrid().get(1)).hasSize(3);
        assertThat(page.itemsGrid().get(1).get(0).id()).isEqualTo(4L);
        assertThat(page.itemsGrid().get(1).get(1).id()).isEqualTo(-1L);
        assertThat(page.itemsGrid().get(1).get(2).id()).isEqualTo(-1L);

        assertThat(page.paging().pageNumber()).isEqualTo(1);
        assertThat(page.paging().pageSize()).isEqualTo(5);
        assertThat(page.paging().hasPrevious()).isFalse();
        assertThat(page.paging().hasNext()).isTrue();
    }

    @Test
    void getItemsPage_withSearch_shouldCallSearchRepositoryMethod() {
        when(itemRepository.searchByTitleOrDescription(eq("мяч"), any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of()));
        when(cartRepository.findAll()).thenReturn(List.of());

        itemService.getItemsPage("  мяч  ", SortType.ALPHA, 1, 5);

        verify(itemRepository).searchByTitleOrDescription(eq("мяч"), any(Pageable.class));
    }

    @Test
    void getItemById_shouldReturnItemDtoWithCartCount() {
        Item item = createTestItem(1L, "Мяч", 2500L);
        when(itemRepository.findById(1L)).thenReturn(Optional.of(item));
        when(cartRepository.findById(1L)).thenReturn(Optional.of(CartItem.builder().itemId(1L).count(4).build()));

        ItemDto dto = itemService.getItemById(1L);

        assertThat(dto.id()).isEqualTo(1L);
        assertThat(dto.title()).isEqualTo("Мяч");
        assertThat(dto.count()).isEqualTo(4);
    }

    @Test
    void getItemById_whenNotFound_shouldThrowNotFound() {
        when(itemRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> itemService.getItemById(99L))
                .isInstanceOf(ResponseStatusException.class);
    }

}

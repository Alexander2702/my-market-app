package ru.yandex.practicum.mymarket.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import ru.yandex.practicum.mymarket.entity.Item;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Тесты для ItemRepository (поиск по названию/описанию, сортировка, пагинация).
 */
public class ItemRepositoryTest extends BaseDataJpaTest {
    @Autowired
    private ItemRepository itemRepository;

    @Test
    void searchByTitleOrDescription_shouldFindItemsIgnoreCase() {
        Page<Item> result = itemRepository.searchByTitleOrDescription(
                "мяч",
                PageRequest.of(0, 10, Sort.by(Sort.Direction.ASC, "id"))
        );

        assertThat(result.getContent()).isNotEmpty();
        assertThat(result.getContent())
                .allMatch(item -> item.getTitle().toLowerCase().contains("мяч")
                        || item.getDescription().toLowerCase().contains("мяч"));
    }

    @Test
    void findAll_shouldSupportPaginationAndPriceSorting() {
        Page<Item> firstPage = itemRepository.findAll(
                PageRequest.of(0, 2, Sort.by(Sort.Direction.ASC, "price"))
        );

        assertThat(firstPage.getContent()).hasSize(2);
        assertThat(firstPage.hasPrevious()).isFalse();
        assertThat(firstPage.hasNext()).isTrue();
        assertThat(firstPage.getContent().get(0).getPrice())
                .isLessThanOrEqualTo(firstPage.getContent().get(1).getPrice());
    }
}


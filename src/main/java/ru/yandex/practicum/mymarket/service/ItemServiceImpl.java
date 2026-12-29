package ru.yandex.practicum.mymarket.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.dto.ItemsPageDto;
import ru.yandex.practicum.mymarket.dto.PagingDto;
import ru.yandex.practicum.mymarket.model.item.SortType;
import ru.yandex.practicum.mymarket.entity.CartItem;
import ru.yandex.practicum.mymarket.entity.Item;
import ru.yandex.practicum.mymarket.mapper.ItemMapper;
import ru.yandex.practicum.mymarket.repository.CartRepository;
import ru.yandex.practicum.mymarket.repository.ItemRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Реализация сервиса для работы с витриной и карточкой товара.
 */
@Service
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final CartRepository cartRepository;
    private final ItemMapper itemMapper;

    public ItemServiceImpl(ItemRepository itemRepository, CartRepository cartRepository, ItemMapper itemMapper) {
        this.itemRepository = itemRepository;
        this.cartRepository = cartRepository;
        this.itemMapper = itemMapper;
    }

    private static final int ITEMS_PER_ROW = 3;

    @Override
    public ItemsPageDto getItemsPage(String search, SortType sort, int pageNumber, int pageSize) {
        int safePageNumber = Math.max(1, pageNumber);
        int safePageSize = Math.max(1, pageSize);

        Sort springSort = switch (sort) {
            case ALPHA -> Sort.by(Sort.Direction.ASC, "title", "id");
            case PRICE -> Sort.by(Sort.Direction.ASC, "price", "id");
            case NO -> Sort.by(Sort.Direction.ASC, "id");
        };

        Pageable pageable = PageRequest.of(safePageNumber - 1, safePageSize, springSort);

        Page<Item> itemsPage = (search != null && !search.isBlank())
                ? itemRepository.searchByTitleOrDescription(search.trim(), pageable)
                : itemRepository.findAll(pageable);

        Map<Long, Integer> cartCounts = cartRepository.findAll().stream()
                .collect(Collectors.toMap(CartItem::getItemId, CartItem::getCount));

        List<ItemDto> flatItems = itemsPage.getContent().stream()
                .map(item -> itemMapper.toDto(item, cartCounts.getOrDefault(item.getId(), 0)))
                .toList();

        List<List<ItemDto>> itemsGrid = splitIntoRows(flatItems);

        PagingDto paging = PagingDto.builder()
                .pageSize(safePageSize)
                .pageNumber(safePageNumber)
                .hasPrevious(itemsPage.hasPrevious())
                .hasNext(itemsPage.hasNext())
                .build();

        return ItemsPageDto.builder()
                .itemsGrid(itemsGrid)
                .paging(paging)
                .build();
    }

    @Override
    public ItemDto getItemById(long id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Товар с id=" + id + " не найден"
                ));

        int countInCart = cartRepository.findById(id)
                .map(CartItem::getCount)
                .orElse(0);

        return itemMapper.toDto(item, countInCart);
    }

    /**
     * Разбивает список товаров на подсписки по 3 карточки, заполняя неполную строку заглушками с id = -1.
     */
    private List<List<ItemDto>> splitIntoRows(List<ItemDto> items) {
        List<List<ItemDto>> rows = new ArrayList<>();
        for (int i = 0; i < items.size(); i += ITEMS_PER_ROW) {
            List<ItemDto> row = new ArrayList<>(ITEMS_PER_ROW);
            for (int j = 0; j < ITEMS_PER_ROW; j++) {
                if (i + j < items.size()) {
                    row.add(items.get(i + j));
                } else {
                    row.add(ItemDto.emptyPlaceholder());
                }
            }
            rows.add(row);
        }
        return rows;
    }
}

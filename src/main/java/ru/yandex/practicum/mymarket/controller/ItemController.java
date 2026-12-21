package ru.yandex.practicum.mymarket.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.dto.ItemsPageDto;
import ru.yandex.practicum.mymarket.enam.CartAction;
import ru.yandex.practicum.mymarket.enam.SortType;
import ru.yandex.practicum.mymarket.service.CartService;
import ru.yandex.practicum.mymarket.service.ItemService;

@Controller
public class ItemController {

    private final ItemService itemService;
    private final CartService cartService;

    public ItemController(ItemService itemService, CartService cartService) {
        this.itemService = itemService;
        this.cartService = cartService;
    }

    /**
     * Эндпоинт получения товаров на странице
     * Доступен сразу по двум адресам: "/" и "/items".
     */
    @GetMapping({"/", "/items"})
    public String getItems(
            @RequestParam(name = "search", defaultValue = "") String search,
            @RequestParam(name = "sort", defaultValue = "NO") SortType sortType,
            @RequestParam(name = "pageNumber", defaultValue = "1") int pageNumber,
            @RequestParam(name = "pageSize", defaultValue = "5") int pageSize,
            Model model
            ) {

        ItemsPageDto pageDto = itemService.getItemsPage(search, sortType, pageNumber, pageSize);

        model.addAttribute("items", pageDto.itemsGrid());
        model.addAttribute("search", search);
        model.addAttribute("sort", sortType.name());
        model.addAttribute("paging", pageDto.paging());
        return "items";
    }

    /**
     * Эндпоинт уменьшения/увеличения количества товара в корзине со страницы товаров в корзине
     */
    @PostMapping("/items")
    public String updateItemFromShowcase(
            @RequestParam(name = "id") Long id,
            @RequestParam(name = "search", defaultValue = "") String search,
            @RequestParam(name = "sort", defaultValue = "NO") SortType sortType,
            @RequestParam(name = "pageNumber", defaultValue = "1") int pageNumber,
            @RequestParam(name = "pageSize", defaultValue = "5") int pageSize,
            @RequestParam(name = "action") CartAction action,
            RedirectAttributes redirectAttributes
            ) {

        cartService.updateItemCount(id, action);
        redirectAttributes.addAttribute("search", search);
        redirectAttributes.addAttribute("sort", sortType);
        redirectAttributes.addAttribute("pageNumber", pageNumber);
        redirectAttributes.addAttribute("pageSize", pageSize);

        return "redirect:/items";
    }

    /**
     * Эндпоинт получения страницы с товаром
     */
    @GetMapping("/items/{id}")
    public String getItem(
            @PathVariable("id") long id,
            Model model
    ) {
        ItemDto itemDto = itemService.getItemById(id);

        model.addAttribute("item", itemDto);
        return "item";
    }

    /**
     * Изменяет количество товара в корзине со страницы карточки товара и заново рендерит шаблон item.
     */
    @PostMapping("/items/{id}")
    public String updateItemFromCard(
            @PathVariable("id") long id,
            @RequestParam("action") CartAction action,
            Model model
    ) {
        cartService.updateItemCount(id, action);

        ItemDto updatedItem = itemService.getItemById(id);
        model.addAttribute("item", updatedItem);
        return "item";
    }
}

package ru.yandex.practicum.mymarket.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.yandex.practicum.mymarket.dto.ItemDto;
import ru.yandex.practicum.mymarket.model.cart.CartAction;
import ru.yandex.practicum.mymarket.service.CartService;

import java.util.List;

@Controller
@RequestMapping("/cart/items")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    /**
     * Отображает страницу корзины со списком добавленных товаров и итоговой суммой.
     */
    @GetMapping
    public String getCartItems(Model model) {
        List<ItemDto> items = cartService.getCartItems();
        long total = cartService.calculateTotal(items);

        model.addAttribute("items", items);
        model.addAttribute("total", total);
        return "cart";
    }

    /**
     * Изменяет количество товара в корзине (PLUS, MINUS, DELETE) и заново рендерит страницу корзины.
     */
    @PostMapping
    public String updateCartItem(
            @RequestParam("id") long id,
            @RequestParam("action") CartAction action,
            Model model
    ) {
        cartService.updateItemCount(id, action);

        List<ItemDto> items = cartService.getCartItems();
        long total = cartService.calculateTotal(items);
        model.addAttribute("items", items);
        model.addAttribute("total", total);
        return "cart";
    }
}

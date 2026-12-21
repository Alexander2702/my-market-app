package ru.yandex.practicum.mymarket.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.yandex.practicum.mymarket.dto.OrderDto;
import ru.yandex.practicum.mymarket.service.OrderService;

import java.util.List;

@Controller
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    /**
     * Отображает список всех оформленных заказов.
     */
    @GetMapping("/orders")
    public String getOrders(Model model) {
        List<OrderDto> allOrders = orderService.getAllOrders();
        model.addAttribute("orders", allOrders);
        return "orders";
    }

    /**
     * Отображает страницу конкретного заказа. Если newOrder=true, показывает уведомление об успешной покупке.
     */
    @GetMapping("/orders/{id}")
    public String getOrder(
            @PathVariable("id") long id,
            @RequestParam(value = "newOrder", defaultValue = "false") boolean newOrder,
            Model model
    ) {
        OrderDto orderDto = orderService.getOrderById(id);
        model.addAttribute("order", orderDto);
        model.addAttribute("newOrder", newOrder);
        return "order";
    }

    @PostMapping("/buy")
    public String createOrder() {
        long createdOrderId  = orderService.createOrderFromCart();
        return "redirect:/orders/" + createdOrderId + "?newOrder=true";
    }
}

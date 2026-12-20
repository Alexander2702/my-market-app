package ru.yandex.practicum.mymarket.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

/**
 * Сущность позиции заказа в таблице order_items.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("ORDER_ITEMS")
public class OrderItem {

    @Id
    private Long id;
    private Long orderId;
    private Long itemId;
    private String title;
    private Long price;
    private Integer count;
}

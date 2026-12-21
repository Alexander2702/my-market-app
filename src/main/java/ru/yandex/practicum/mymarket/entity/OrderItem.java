package ru.yandex.practicum.mymarket.entity;

import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

/**
 * Сущность позиции заказа в таблице order_items.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table
public class OrderItem {

    @Id
    private Long id;
    private Long orderId;
    private Long itemId;
    private String title;
    private Long price;
    private Integer count;
}

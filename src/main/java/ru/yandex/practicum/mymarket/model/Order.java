package ru.yandex.practicum.mymarket.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

/**
 * Сущность заказа в таблице orders.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("ORDERS")
public class Order {

    @Id
    private Long id;
    private Long totalSum;
}

package ru.yandex.practicum.mymarket.entity;

import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

/**
 * Сущность заказа в таблице orders.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table
public class Order {

    @Id
    private Long id;
    private Long totalSum;
}

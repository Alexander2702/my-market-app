package ru.yandex.practicum.mymarket.entity;

import jakarta.persistence.*;
import lombok.*;


/**
 * Сущность позиции заказа в таблице order_items.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "order_items")
@Entity
@Getter
@Setter
@Builder
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Long itemId;
    @Column(length = 2000)
    private String title;
    @Column(nullable = false)
    private Long price;
    @Column(nullable = false)
    private Integer count;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;
}

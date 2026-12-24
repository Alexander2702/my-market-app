package ru.yandex.practicum.mymarket.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Сущность товара в таблице items.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Getter
@Setter
@Table(name = "items")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String title;
    @Column(length = 2000)
    private String description;
    @Column(name = "img_path", nullable = false)
    private String imgPath;
    @Column(nullable = false)
    private Long price;
}

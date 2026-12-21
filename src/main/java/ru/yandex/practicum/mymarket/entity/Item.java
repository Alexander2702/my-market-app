package ru.yandex.practicum.mymarket.entity;

import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

/**
 * Сущность товара в таблице items.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table
@Builder
public class Item {

    @Id
    private Long id;
    private String title;
    private String description;
    private String imgPath;
    private Long price;
}

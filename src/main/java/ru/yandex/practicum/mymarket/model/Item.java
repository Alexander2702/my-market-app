package ru.yandex.practicum.mymarket.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

/**
 * Сущность товара в таблице items.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("ITEMS")
public class Item {

    @Id
    private Long id;
    private String title;
    private String description;
    private String imgPath;
    private Long price;
}

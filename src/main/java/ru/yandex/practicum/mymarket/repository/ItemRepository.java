package ru.yandex.practicum.mymarket.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.yandex.practicum.mymarket.entity.Item;

/**
 * Методы findAll(Pageable) и findById(Long) наследуются автоматически.
 */
public interface ItemRepository extends JpaRepository<Item, Long> {

    /**
     * Ищет товары по подстроке в названии или описании без учета регистра,
     * применяя пагинацию и сортировку из Pageable.
     */
    @Query("""
            SELECT i FROM Item i
            WHERE LOWER(i.title) LIKE LOWER(CONCAT('%', :search, '%'))
               OR LOWER(i.description) LIKE LOWER(CONCAT('%', :search, '%'))
            """)
    Page<Item> searchByTitleOrDescription(@Param("search") String search, Pageable pageable);
}

package ru.yandex.practicum.mymarket;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import ru.yandex.practicum.mymarket.repository.CartRepository;
import ru.yandex.practicum.mymarket.repository.OrderRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class MyMarketAppApplicationTests {
	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private CartRepository cartRepository;

	@Autowired
	private OrderRepository orderRepository;

	@BeforeEach
	@AfterEach
	void cleanUpTestData() {
		// Очищаем тестовые данные
		orderRepository.deleteAll();
		cartRepository.deleteAll();
	}

	@Test
	void fullPurchaseScenario_shouldWorkEndToEnd() throws Exception {
		//Открываем главную витрину
		mockMvc.perform(get("/"))
				.andExpect(status().isOk())
				.andExpect(view().name("items"));

		//Добавляем товар (id = 1) в корзину дважды
		mockMvc.perform(post("/items/1").param("action", "PLUS"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/items/1"));

		mockMvc.perform(post("/items/1").param("action", "PLUS"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/items/1"));

		assertThat(cartRepository.findById(1L)).isPresent()
				.get()
				.extracting("count")
				.isEqualTo(2);

		// Проверяем страницу корзины
		mockMvc.perform(get("/cart/items"))
				.andExpect(status().isOk())
				.andExpect(view().name("cart"));

		// Оформляем покупку
		mockMvc.perform(post("/buy"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrlPattern("/orders/*?newOrder=true"));

		//Проверяем, что корзина очистилась, а заказ сохранился
		assertThat(cartRepository.findAll()).isEmpty();
		assertThat(orderRepository.findAll()).hasSize(1);

		long createdOrderId = orderRepository.findAll().getFirst().getId();

		// Проверяем страницу списка заказов и страницу конкретного заказа
		mockMvc.perform(get("/orders"))
				.andExpect(status().isOk())
				.andExpect(view().name("orders"));

		mockMvc.perform(get("/orders/" + createdOrderId).param("newOrder", "true"))
				.andExpect(status().isOk())
				.andExpect(view().name("order"));
	}

}

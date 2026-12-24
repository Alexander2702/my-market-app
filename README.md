# Витрина интернет-магазина (`my-market-app`)

Веб-приложение интернет-магазина на блокирующем стеке **Spring Boot 3 (Java 21)** с использованием **Spring Web MVC**, **Thymeleaf**, **Spring Data JPA (Hibernate)** и встраиваемой базы данных **H2**.

## Функциональность

* **Витрина товаров (`/` и `/items`):** просмотр каталога сеткой по 3 карточки в ряд, поиск по названию и описанию, сортировка (по умолчанию, по алфавиту, по цене), пагинация (2, 5, 10, 20, 50, 100 товаров на странице) и управление количеством товара в корзине.
* **Карточка товара (`/items/{id}`):** подробное описание, изображение, цена и изменение количества в корзине.
* **Корзина покупателя (`/cart/items`):** список добавленных товаров, изменение количества (`+` / `-`), удаление позиции (`DELETE`), автоматический подсчет итоговой стоимости и оформление покупки (`POST /buy`).
* **Заказы (`/orders` и `/orders/{id}`):** список всех оформленных заказов и детальная страница каждого заказа с составом и суммой.
* **Загрузка изображений (`/images/{filename}`):** эндпоинт для отдачи изображений товаров.

## Технологический стек

* **Java 21**
* **Spring Boot 3.4** (`spring-boot-starter-web`, `spring-boot-starter-thymeleaf`, `spring-boot-starter-data-jpa`)
* **Hibernate ORM** и база данных **H2** (in-memory)
* **Lombok**
* **JUnit 5, Mockito, Spring Boot Test (`@SpringBootTest`, `@WebMvcTest`, `@DataJpaTest`), MockMvc**
* **Maven** и **Docker**

---

## Сборка и запуск

### 1. В среде разработки (IntelliJ IDEA)

1. Клонируйте репозиторий и откройте директорию `my-market-app` как **Maven-проект**.
2. Дождитесь индексации и загрузки зависимостей Maven (при необходимости нажмите **Reload All Maven Projects**).
3. Убедитесь, что в настройках проекта (**File → Project Structure → Project**) выбрана **JDK 21**.
4. Запустите главный класс `ru.yandex.practicum.mymarket.MyMarketAppApplication`.
5. Откройте в браузере: `http://localhost:8080` (консоль БД H2 доступна по адресу `http://localhost:8080/h2-console`, JDBC URL: `jdbc:h2:mem:mymarket`, пользователь: `sa`, пароль пустой).

### 2. Локально через Maven и Executable JAR

Перейдите в корневую директорию проекта (`my-market-app`) и выполните в терминале:

* **Запуск через Maven-плагин:**
  ```bash
  mvn spring-boot:run
  ```

* **Сборка Executable JAR и запуск:**
  ```bash
  mvn clean package
  java -jar target/my-market-app-0.0.1-SNAPSHOT.jar
  ```

После запуска приложение будет доступно по адресу: `http://localhost:8080`.

### 3. Запуск в Docker

Из корневой директории проекта (где находится `Dockerfile`) выполните:

1. **Сборка Docker-образа:**
   ```bash
   docker build -t my-market-app .
   ```

2. **Запуск контейнера с пробросом порта 8080:**
   ```bash
   docker run -d -p 8080:8080 --name my-market my-market-app
   ```

3. Откройте в браузере `http://localhost:8080`. Для остановки контейнера выполните `docker stop my-market`.

---

## Запуск тестов

Для прогона всех модульных и интеграционных тестов выполните:

```bash
mvn test
```
# Этап 1: Сборка Executable JAR с помощью Maven и JDK 21
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app

# Сначала копируем pom.xml и скачиваем зависимости (для кеширования слоев Docker)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Копируем исходный код и собираем JAR (тесты прогоняем отдельно на этапе CI/локально)
COPY src ./src
RUN mvn clean package -DskipTests -B

# Этап 2: Финальный легковесный образ только с JRE 21 для запуска приложения
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Копируем собранный Executable JAR из первого этапа
COPY --from=build /app/target/*.jar app.jar

# Открываем порт 8080 для доступа из браузера
EXPOSE 8080

# Запускаем Spring Boot приложение
ENTRYPOINT ["java", "-jar", "app.jar"]
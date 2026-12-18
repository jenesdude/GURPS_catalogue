# GURPS Character Creator

Веб-приложение для создания и управления персонажами настольной ролевой системы GURPS.

## Технологии

- Java 17
- Spring Boot 3.2.5
- Spring Data JPA
- Thymeleaf
- H2 Database
- Maven

## Требования

- Java 17 или выше
- Maven 3.6+ (для сборки из исходников)

## Запуск

### Из готового JAR

1. Соберите JAR командой:
   ```bash
   mvn clean package.
2. Запустите файл ```start.bat``` в папке ```src\target``` (важно проверить название файла).
3. Если запуск неуспешен, запустите команду через консоль: ```java -jar target\gurps-creator-1.0-SNAPSHOT.jar```.
4. Откройте в браузере: http://localhost:8080.

## Структура проекта

- ```src/main/java/com/gurps/model/``` — модели данных (Character, Trait, Skill)
- ```src/main/java/com/gurps/repository/``` — репозитории JPA
- ```src/main/java/com/gurps/service/``` — бизнес-логика
- ```src/main/java/com/gurps/controller/``` — контроллеры Spring MVC
- ```src/main/resources/templates/``` — Thymeleaf-шаблоны

### Особенности реализации

- Использование @ElementCollection для хранения атрибутов
- Принцип Single Source of Truth для подсчёта очков
- Разделение базовых и производных характеристик
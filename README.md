# geldboerse
Backend for a personal budgeting web app

## Стек
___
**Язык и платформа** - Java 25, Spring Boot 4.2.1\
**База данных** - PostgreSQL, Spring Data JPA, Liquibase\
**Инфраструктура и Сборка** - Docker Compose, Maven 

## Маршруты
___
#### Категории **/api/v1/categories**
GET / - получить список всех категорий\
GET /{id} - получить категорию по id\
POST / - создать новую категорию\
PUT /{id} - обновить существующую категорию\
DELETE /{id} - удалить категорию
___
#### Транзакции **/api/v1/transactions**
GET / - получить список всех транзакций\
GET /?type=INCOME/EXPENSE - получить список всех транзакций по типу\
GET /{id} - получить транзакцию по id\
POST / - создать транзакцию\
PUT /{id} - обновить существующую транзакцию\
DELETE /{id} - удалить транзакцию
___
#### Баланс /api/v1/balance
GET / - получить текущий баланс
___
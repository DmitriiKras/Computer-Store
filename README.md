# 🖥️ Computer Store API

Backend-приложение для магазина компьютеров и комплектующих, разработанное на Spring Boot.

Проект выполнен в рамках тестового задания на позицию Java Backend Developer.

---

## 📌 Описание системы

Приложение представляет собой RESTful API для управления товарами компьютерного магазина.

Поддерживаются следующие типы товаров:

- 🖥 Desktop Computers
- 💻 Laptops
- 🖥 Monitors
- 💾 Hard Drives

---

## 🧾 Бизнес-модель

Каждый товар содержит общие характеристики:

- Серийный номер (serial number)
- Производитель (manufacturer)
- Цена (price)
- Количество на складе (quantity)

Дополнительные характеристики:

- Desktop Computer → форм-фактор (DESKTOP / NETTOP / MONOBLOCK)
- Laptop → размер (13 / 14 / 15 / 17 inches)
- Monitor → диагональ экрана
- Hard Drive → объем памяти

---

## 🚀 Функциональность API

Реализованы следующие операции:

- Добавление товара
- Обновление товара
- Получение всех товаров (с фильтрацией по типу)
- Получение товара по ID

---

## 🛠 Технологический стек

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate ORM
- PostgreSQL
- Docker / Docker Compose
- Maven

---

## 🏗 Архитектура

Controller → Service → Factory → Repository → Database

Используемые подходы:

- DTO слой (разделение API и Entity)
- Factory Pattern (создание разных типов товаров)
- JPA Inheritance Strategy (JOINED)
- Global Exception Handling (@RestControllerAdvice)
- Чистая слоистая архитектура

---

## 📦 Запуск проекта

### 1. Запуск базы данных

docker-compose up -d

---

### 2. Сборка проекта

mvn clean install

---

### 3. Запуск приложения

mvn spring-boot:run

---

## 📡 API Endpoints

### ➕ Создание товара

POST /products

```json
{
  "type": "LAPTOP",
  "serialNumber": "SN12345",
  "manufacturer": "Lenovo",
  "price": 1200,
  "quantity": 10,
  "laptopSize": "SIZE_15"
}
```

### ✏️ Обновление товара

PUT /products/{id}

Примеры JSON для обновления:
```json
{
  "type": "LAPTOP",
  "serialNumber": "SN-UPDATED-1001",
  "manufacturer": "Apple",
  "price": 2500,
  "quantity": 5,
  "laptopSize": "SIZE_14",
  "formFactor": null,
  "diagonal": null,
  "capacity": null
}
```

```json
{
  "type": "DESKTOP",
  "serialNumber": "DESK-2001",
  "manufacturer": "Dell",
  "price": 1800,
  "quantity": 3,
  "formFactor": "MONOBLOCK",
  "laptopSize": null,
  "diagonal": null,
  "capacity": null
}
```

```json
{
  "type": "MONITOR",
  "serialNumber": "MON-9001",
  "manufacturer": "Samsung",
  "price": 400,
  "quantity": 15,
  "diagonal": 27.0,
  "laptopSize": null,
  "formFactor": null,
  "capacity": null
}
```

```json
{
"type": "HARD_DRIVE",
"serialNumber": "HDD-7777",
"manufacturer": "Seagate",
"price": 120,
"quantity": 50,
"capacity": 2000,
"laptopSize": null,
"formFactor": null,
"diagonal": null
}
```

### 📄 Получение всех товаров

GET /products

Фильтрация по типу:

/products?type=LAPTOP
/products?type=MONITOR
/products?type=DESKTOP
/products?type=HARD_DRIVE

### 🔍 Получение товара по ID

GET /products/{id}

### ⚠️ Ошибки

Пример ответа при ошибке:

```json
{
"timestamp": "2026-05-16T13:00:00",
"status": 404,
"error": "Product with id 1 not found"
}
```

### 🧠 Особенности реализации
- Использована JPA стратегия наследования JOINED
- Создание объектов вынесено в Factory
- DTO используется для всех API запросов
- Централизованная обработка ошибок
- Единый REST контроллер
- Чистая архитектура без дублирования логики
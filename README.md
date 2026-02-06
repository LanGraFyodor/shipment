# Система учёта поставок фруктов

## Описание

REST API для учёта поставок фруктов (груш и яблок) от поставщиков с возможностью:
- Управления справочниками поставщиков и видов продукции
- Фиксации цен поставщиков на определённый период
- Приёмки поставок с несколькими видами продукции
- Формирования отчётов по поступлениям за период

## Технологии

- Java 17
- Spring Boot 3.2.2
- Spring Data JPA (Hibernate)
- PostgreSQL 15
- Docker & Docker Compose
- OpenAPI 3.0 (Swagger UI)
- Lombok

## Быстрый старт (Docker)

### Требования
- Docker Desktop (установлен и запущен)

### Шаги запуска

1. **Откройте терминал** в папке проекта:

2. **Запустите проект:**
   ```bash
   docker compose up --build
   ```

3. **Дождитесь сообщения:**
   ```
   Started NordDeliveryApplication in X.XXX seconds
   ```

4. **Откройте в браузере:**
   - Swagger UI: http://localhost:8080/swagger-ui.html
   - API: http://localhost:8080/api/suppliers

### Остановка проекта
```bash
Ctrl+C
docker compose down
```

## Swagger UI

После запуска приложения документация API доступна по адресу:
- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/api-docs

## Структура API

### Поставщики (`/api/suppliers`)
| Метод | Путь | Описание |
|-------|------|----------|
| GET | `/api/suppliers` | Список всех поставщиков |
| GET | `/api/suppliers/{id}` | Поставщик по ID |
| POST | `/api/suppliers` | Создать поставщика |
| PUT | `/api/suppliers/{id}` | Обновить поставщика |
| DELETE | `/api/suppliers/{id}` | Удалить поставщика |

### Виды продукции (`/api/product-types`)
| Метод | Путь | Описание |
|-------|------|----------|
| GET | `/api/product-types` | Список всех видов продукции |
| GET | `/api/product-types/{id}` | Вид продукции по ID |
| POST | `/api/product-types` | Создать вид продукции |
| PUT | `/api/product-types/{id}` | Обновить вид продукции |
| DELETE | `/api/product-types/{id}` | Удалить вид продукции |

### Цены поставщиков (`/api/supplier-prices`)
| Метод | Путь | Описание |
|-------|------|----------|
| GET | `/api/supplier-prices` | Все цены |
| GET | `/api/supplier-prices/{id}` | Цена по ID |
| GET | `/api/supplier-prices/supplier/{id}` | Цены поставщика |
| POST | `/api/supplier-prices` | Установить цену |
| PUT | `/api/supplier-prices/{id}` | Обновить цену |
| DELETE | `/api/supplier-prices/{id}` | Удалить цену |

### Поставки (`/api/deliveries`)
| Метод | Путь | Описание |
|-------|------|----------|
| GET | `/api/deliveries` | Список всех поставок |
| GET | `/api/deliveries/{id}` | Поставка по ID |
| POST | `/api/deliveries` | Создать поставку (приёмка) |
| DELETE | `/api/deliveries/{id}` | Удалить поставку |

### Отчёты (`/api/reports`)
| Метод | Путь | Описание |
|-------|------|----------|
| GET | `/api/reports/deliveries?from=DATE&to=DATE` | Отчёт по поставкам за период |

## Примеры запросов

### Создание поставки (приёмка)

```bash
curl -X POST http://localhost:8080/api/deliveries \
  -H "Content-Type: application/json" \
  -d '{
    "supplierId": 1,
    "documentNumber": "ПСТ-001",
    "items": [
      { "productTypeId": 1, "weightKg": 150.5 },
      { "productTypeId": 3, "weightKg": 200.0 }
    ]
  }'
```

### Получение отчёта за период

```bash
curl "http://localhost:8080/api/reports/deliveries?from=2026-01-01&to=2026-12-31"
```

### Пример ответа отчёта

```json
{
  "periodFrom": "2026-01-01",
  "periodTo": "2026-12-31",
  "suppliers": [
    {
      "supplierId": 1,
      "supplierName": "Фруктовый мир",
      "products": [
        {
          "productTypeId": 1,
          "productTypeName": "Груша Конференция",
          "productCategory": "Груша",
          "totalWeightKg": 150.50,
          "totalCost": 22575.00
        },
        {
          "productTypeId": 3,
          "productTypeName": "Яблоко Антоновка",
          "productCategory": "Яблоко",
          "totalWeightKg": 200.00,
          "totalCost": 16000.00
        }
      ],
      "totalWeightKg": 350.50,
      "totalCost": 38575.00
    }
  ],
  "grandTotalWeightKg": 350.50,
  "grandTotalCost": 38575.00
}
```

## Начальные данные

При первом запуске автоматически создаются:

### Поставщики
1. **Фруктовый мир** - г. Москва
2. **АгроПоставка** - г. Краснодар  
3. **ЮгФрукт** - г. Ростов-на-Дону

### Виды продукции
- Груша Конференция
- Груша Вильямс
- Яблоко Антоновка
- Яблоко Голден

### Цены (действуют весь 2026 год)
| Продукт | Фруктовый мир | АгроПоставка | ЮгФрукт |
|---------|---------------|--------------|---------|
| Груша Конференция | 150.00 ₽/кг | 142.50 ₽/кг | 157.50 ₽/кг |
| Груша Вильямс | 130.00 ₽/кг | 123.50 ₽/кг | 136.50 ₽/кг |
| Яблоко Антоновка | 80.00 ₽/кг | 76.00 ₽/кг | 84.00 ₽/кг |
| Яблоко Голден | 120.00 ₽/кг | 114.00 ₽/кг | 126.00 ₽/кг |

## Локальный запуск (без Docker)

1. Убедитесь, что PostgreSQL запущен и создана база данных `nord_db`

2. Настройте переменные окружения или измените `application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/nord_db
    username: nord_user
    password: nord_pass
```

3. Запустите приложение:
```bash
mvn spring-boot:run
```

## Структура проекта

```
src/main/java/org/example/nord/
├── NordDeliveryApplication.java   # Главный класс
├── config/
│   └── DataInitializer.java       # Инициализация данных
├── controller/                    # REST контроллеры
│   ├── DeliveryController.java
│   ├── ProductTypeController.java
│   ├── ReportController.java
│   ├── SupplierController.java
│   └── SupplierPriceController.java
├── dto/                           # Data Transfer Objects
├── entity/                        # JPA сущности
├── exception/
│   └── GlobalExceptionHandler.java
├── repository/                    # Spring Data репозитории
└── service/                       # Бизнес-логика
```



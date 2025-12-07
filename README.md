# FirstAutoTests

Проект с автотестами на Java + Selenium + JUnit

## Структура проекта

- `src/main/java/org/example/pages/` — Page Object классы
- `src/test/java/` — тестовые классы
- `src/main/resources/` — конфигурационные файлы

## Тесты

1. **TextInputTest** — проверка обновления текста кнопки
2. **AlertTest** — работа с алертами (проверка по дням недели)
3. **MouseOverTest** — тесты на наведение мыши

## Запуск тестов

```bash
mvn test
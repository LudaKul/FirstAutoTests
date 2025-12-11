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
4. **MultipleWindowsTest** — работа с несколькими окнами браузера
5. **FileUploadTest** — тест загрузки одиночного файла
6. **FileUploadMultipleTest** — тест загрузки нескольких файлов
7. **DynamicTableTest** — тестирование динамических таблиц
8. **BaseTest** — базовый тестовый класс
9. **GoogleTest** — тест поиска Google
   


## Запуск тестов

```bash
mvn test

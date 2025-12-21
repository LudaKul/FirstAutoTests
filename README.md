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
4. **AjaxTest** — работа с AJAX-запросами (ожидание завершения и подсчёт элементов)
5. **BaseTest** — базовый класс тестов с настройкой Selenide, WebDriverManager и утилитами
6. **DynamicTableTest** — проверка значения CPU в динамической таблице
7. **FileUploadMultipleTest** — множественная загрузка файлов и проверка списка
8. **FileUploadTest** — базовая проверка загрузки одного файла
9. **HiddenLayersTest** — проверка блокировки кнопки после первого клика
10. **MultipleWindowsTest** — работа с несколькими вкладками браузера
11. **SampleAppPageTest** — комплексное тестирование логина (негативные и позитивные сценарии)
12. **GoogleTest** — проверка поиска и навигации в Wikipedia

## Запуск тестов 

```bash
mvn test

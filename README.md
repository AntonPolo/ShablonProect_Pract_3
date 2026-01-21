- diagnostics/ — диагностическая записка и план рефакторинга
- design/ — UML-диаграмма
- src/ — каркас 
- tests/ — тесты 
- https://github.com/AntonPolo/ShablonProect_Pract_3.git

## Конфигурация

Проект использует файл конфигурации для выбора реализации источника данных.

### Файл конфигурации
- Расположение: `src/main/resources/config.properties`
- Формат: `ключ=значение`
- `dataSourceType` — источник данных (`db`, `file`, `web`)
- `notificationProvider` — провайдер уведомлений (`providera`, `providerb`)

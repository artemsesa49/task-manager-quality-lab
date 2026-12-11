# Лабораторная работа: качество Java-кода, исключения и логирование

Проект **Task Manager Quality Lab** — учебное REST-приложение для управления задачами.
Работа посвящена статическому анализу Java-кода, исправлению дефектов, обработке
исключений, настройке журналирования и автоматизации проверок качества в CI.

## Технологии

- Java 21, Spring Boot 3.5.16, Apache Maven;
- JUnit 5, Mockito, JaCoCo;
- Checkstyle, PMD, SpotBugs;
- SLF4J, Logback;
- Git, GitHub Actions.

## Структура проекта

| Путь | Назначение |
| --- | --- |
| `src/main/java` | исходный код приложения |
| `src/main/resources` | конфигурация приложения и Logback |
| `src/test/java` | модульные и интеграционные тесты |
| `docs/baseline` | отчёты анализа до исправлений |
| `docs/after` | отчёты анализа после исправлений |
| `docs/evidence` | журналы, архивы, скриншоты и подтверждения |
| `.github/workflows` | конфигурация GitHub Actions |
| `pom.xml` | конфигурация Maven-проекта |

## Команды

```powershell
# модульные тесты
mvn -B -ntp clean test

# статический анализ без тестов
mvn -B -ntp -DskipTests clean compile checkstyle:checkstyle pmd:pmd spotbugs:spotbugs

# полная проверка quality gate
mvn -B -ntp -Pquality-gate clean verify

# запуск приложения
mvn spring-boot:run
```

## REST API

| Метод | Путь | Назначение |
| --- | --- | --- |
| `GET` | `/api/tasks` | список задач, фильтр `?priority=HIGH` |
| `GET` | `/api/tasks/{id}` | задача по идентификатору |
| `POST` | `/api/tasks` | создание задачи |
| `PATCH` | `/api/tasks/{id}/status` | изменение статуса |
| `PATCH` | `/api/tasks/{id}/priority` | изменение приоритета |
| `DELETE` | `/api/tasks/{id}` | удаление задачи |

## Журналирование

Конфигурация находится в `src/main/resources/logback-spring.xml`.
Поддерживаются переменные окружения:

- `LOG_DIR` — каталог журналов (по умолчанию `logs`);
- `APP_LOG_LEVEL` — уровень приложения (по умолчанию `INFO`);
- `LOG_MAX_FILE_SIZE` — размер файла до ротации (по умолчанию `10MB`).

Журнал пишется в консоль и в `logs/task-manager.log`, архивы — в `logs/archive`.
Каждый HTTP-запрос получает идентификатор `X-Request-Id`, который попадает в MDC
и в каждую запись журнала.

## Результаты проверки

- модульные тесты: 11 успешно;
- интеграционные тесты: 5 успешно;
- Checkstyle: 0 нарушений;
- PMD: 0 нарушений;
- SpotBugs: 0 замечаний;
- отчёт JaCoCo сформирован.

## CI

Workflow `.github/workflows/quality.yml` запускается на `windows-latest`, устанавливает
Temurin JDK 21 и выполняет `mvn -B -ntp -Pquality-gate clean verify`. Артефакт
`java-quality-reports` содержит отчёты анализаторов, Surefire, Failsafe и JaCoCo.

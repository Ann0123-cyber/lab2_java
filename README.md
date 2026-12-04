# Лабораторна робота №2 — Частотний аналізатор тексту

Лабораторна робота №2 з курсу «Технології розробки на платформі Java» (КПІ).
Тема роботи — збірка проєкту за допомогою Gradle та використання Java Collections Framework.

Проєкт містить клас `WordCounter`, який аналізує список рядків тексту:
підраховує, скільки разів зустрічається кожне слово, і повертає множину унікальних слів.
Для реалізації використано лише стандартні колекції `java.util`, поведінку класу повністю покрито модульними тестами JUnit 5.

## Розрахунок варіанта

- Номер у списку: `N = 17`
- Формула: `V = N mod 3`
- `V = 17 mod 3 = 2`

Варіант 2 — **«Частотний аналізатор тексту»**.

## Клас `WordCounter`

Пакет: `ua.kpi.comsys.collections`

| Метод | Опис |
|---|---|
| `Map<String, Integer> countWords(List<String> textLines)` | Повертає мапу «слово → кількість входжень» по всіх рядках |
| `Set<String> getUniqueWords(List<String> textLines)` | Повертає множину всіх унікальних слів |

### Правила обробки тексту

- **Слово** — послідовність латинських літер і цифр (`[A-Za-z0-9]+`).
  Усі інші символи (пробіли, розділові знаки, підкреслення, кирилиця тощо) вважаються роздільниками.
  Це стосується і латинських літер з діакритикою: з рядка `café_ü` буде виділено лише слово `caf`,
  бо `é`, `_` і `ü` не входять до `[A-Za-z0-9]`.
- Усі слова приводяться до нижнього регістру через `toLowerCase(Locale.ROOT)`,
  тому `Java`, `JAVA` і `java` — це одне слово `java`.
- Порожні слова не враховуються.
- Кількість входжень сумується по всіх рядках списку.
- Порожній список повертає порожню мапу / порожню множину.
- Якщо замість списку передано `null`, обидва методи кидають
  `IllegalArgumentException` з повідомленням `textLines cannot be null`.

### Рішення щодо `null`-елементів

Якщо окремий елемент списку дорівнює `null`, такий рядок **пропускається**:
він не містить жодного слова, тому не впливає на результат, і метод не кидає `NullPointerException`.
Решта рядків списку обробляється як зазвичай.

Приклад:

```java
WordCounter counter = new WordCounter();
List<String> lines = Arrays.asList("Hello, world!", null, "hello Java");

counter.countWords(lines);     // {hello=2, world=1, java=1}
counter.getUniqueWords(lines); // [hello, world, java]
```

Порядок елементів у мапі та множині не гарантується (`HashMap`, `HashSet`).

## Запуск

Linux / macOS:

```
./gradlew build
./gradlew test
```

Windows:

```
gradlew.bat build
gradlew.bat test
```

Звіт про покриття тестами (JaCoCo) формується автоматично після тестів:
`build/reports/jacoco/test/html/index.html`.

## Структура проєкту

```
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── src/
│   ├── main/java/ua/kpi/comsys/collections/WordCounter.java
│   └── test/java/ua/kpi/comsys/collections/WordCounterTest.java
├── build.gradle.kts
├── settings.gradle.kts
├── gradlew
└── gradlew.bat
```

## Використані технології

- Java 17
- Gradle (Kotlin DSL) з Gradle Wrapper
- Gradle Version Catalog (`gradle/libs.versions.toml`)
- JUnit 5
- JaCoCo — перевірка покриття тестами

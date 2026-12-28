# DJDK-Console
DJDK Dolgan Java Development Kit S1mple Java utility kit for beginners to build console programs and games
# DJDK — Dolgan Java Development Kit (Console Edition 1.0.0)

**s1mple utility kit for starters to make console programs and games**  
Разработчик: **LookLikeSoft** (Saniev Dolgan)


# DJDK — Dolgan Java Development Kit (Console Edition 1.0.0)

**s1mple utility kit for starters to make console programs and games**  
Author: **LookLikeSoft** (Saniev Dolgan)

**DJDK (Console Edition)** is a lightweight Java utility library designed for beginners, students, and text-based game creators. It hides verbose standard boilerplate (`Scanner`, `try-catch`, `Thread.sleep`, ANSI escape codes, and ASCII art) behind clean, readable one-line methods.

---

## Why DJDK?
In standard Java, even reading an integer safely without crashing or printing colored text with a typewriter delay requires dozens of lines of boilerplate code. With **DJDK**, your code stays short, clean, and focused on your program logic or game story.

---

## Installation & Setup

### Option 1: Using Source Code (Fastest)
1. Click the green **`<> Code`** button at the top of this page -> **`Download ZIP`** and extract the archive.
2. Copy the **`MyKit`** folder (containing `DJDK.java`) into your project's `src` directory.
3. Add a static import at the top of your main Java file:
   ```java
   import static MyKit.DJDK.*;
   ```

### Option 2: Using a `.jar` file in Eclipse (External Library)
1. Download `DJDK-Console-1.0.0.jar` from the **Releases** section on the right.
2. In Eclipse, right-click your project -> **Properties** -> **Java Build Path**.
3. Open the **Libraries** tab, select **Classpath** -> click **Add External JARs...** and choose the downloaded `.jar` file.
4. Click **Apply and Close**.

> **Note for Eclipse users:** To render ANSI colors properly instead of raw codes like `[31m`, make sure ANSI support is enabled in Eclipse (`Window -> Preferences -> Run/Debug -> Console -> ANSI Support` or install the **ANSI Escape in Console** plugin from Eclipse Marketplace).

---

## Complete API Reference (v1.0.0)

### 1. Output & Formatting

| Method | Description | Example |
| :--- | :--- | :--- |
| `line(txt)` | Prints a line with a newline (wrapper for `println`) | `line("Hello, world!");` |
| `say(txt)` | Prints text without a newline (wrapper for `print`) | `say("Loading...");` |
| `colorLine(color, txt)` | Prints text in the specified ANSI color and resets it | `colorLine(GREEN, "Success!");` |
| `name(num, rc, go)` | Prints a title framed by `num` characters of `rc` | `name(20, '=', "MENU");` |
| `titles()` | Prints library and author information | `titles();` |

**Available color constants:** `RED`, `GREEN`, `YELLOW`, `BLUE`, `PURPLE`, `CYAN`, `RESET`.

### 2. Animations & Game Elements

| Method | Description | Example |
| :--- | :--- | :--- |
| `sleep(ms)` | Pauses execution for `ms` milliseconds without `try-catch` | `sleep(1000);` |
| `typewriter(txt, ms)` | Prints text character-by-character with a `ms` delay | `typewriter("Hello...", 40);` |
| `ColorTypeWriter(color, txt, ms)` | Colored typewriter animation effect | `ColorTypeWriter(CYAN, "Hacking...", 30);` |
| `hpBar(name, hp, maxHp)` | Draws an HP bar (automatically turns red at <= 30% HP) | `hpBar("Hero", 25, 100);` |
| `cat(say)` | Draws an ASCII cat with a speech bubble | `cat("Meow! Good luck!");` |
| `dog(say)` | Draws an ASCII dog with a speech bubble | `dog("Woof! Enemy ahead!");` |

### 3. Input, Menus & Random

| Method | Description | Example |
| :--- | :--- | :--- |
| `input(prompt)` | Displays a prompt and reads a string from the console | `String name = input("Name: ");` |
| `inputInt(prompt)` | Safe integer input (prevents crashes on invalid text) | `int age = inputInt("Age: ");` |
| `menu(title, options...)` | Displays a numbered menu and returns the chosen option index | `int c = menu("Menu", "Play", "Exit");` |
| `randomInt(max)` | Returns a random integer from `0` to `max - 1` | `int r = randomInt(10);` |
| `chance(percent)` | Returns `true` with the given percentage probability | `if (chance(25)) { ... }` |

---

## Quick Example: Mini-Game in 15 Lines

```java
import static MyKit.DJDK.*;

public class DemoGame {
    public static void main(String[] args) {
        titles();
        String player = input("Enter hero name: ");
        ColorTypeWriter(CYAN, "Welcome, " + player + "!", 35);

        int choice = menu("YOUR ACTION", "Attack the Boss", "Call the Dog for help");
        hpBar("Dark Cat", 30, 100);

        if (choice == 1 && chance(50)) {
            colorLine(GREEN, "Critical hit!");
            cat("Meow... That hurt!");
        } else {
            dog("Woof! I've got your back!");
        }
    }
}
```

---

## Roadmap
* **DJDK Console Edition 1.1.0** — one-line file I/O, code execution timers, and extra string helpers.
* **DJDK Swing Edition 1.0.0** — a separate edition for building Java Swing GUI apps without verbose boilerplate code.


**DJDK (Console Edition)** — лёгкая утилитарная библиотека на Java для новичков, студентов и создателей текстовых игр. Она прячет громоздкий стандартный код (`Scanner`, `try-catch`, `Thread.sleep`, ANSI-последовательности и ASCII-графику) за простыми и понятными однострочными методами.

---

## Зачем это нужно?
В обычной Java даже ввод числа с защитой от ошибок или вывод цветного текста с задержкой занимают десятки строк кода. С **DJDK** ваш код становится короче, читабельнее и фокусируется на логике программы или сюжете игры.

---

## Как установить и подключить

### Способ 1: Через исходный код (самый быстрый)
1. Нажмите зелёную кнопку **`<> Code`** вверху этой страницы -> **`Download ZIP`** и распакуйте архив.
2. Скопируйте папку **`MyKit`** (вместе с файлом `DJDK.java`) в папку `src` вашего Java-проекта.
3. В начале вашего основного файла добавьте импорт:
   ```java
   import static MyKit.DJDK.*;
   ```

### Способ 2: Через `.jar` файл в Eclipse (как внешнюю библиотеку)
1. Скачайте готовый файл `DJDK-Console-1.0.0.jar` из раздела **Releases** справа.
2. В Eclipse нажмите правой кнопкой мыши по вашему проекту -> **Properties** -> **Java Build Path**.
3. Перейдите на вкладку **Libraries**, выделите **Classpath** -> нажмите **Add External JARs...** и выберите скачанный `.jar` файл.
4. Нажмите **Apply and Close**.

> **Важно для пользователей Eclipse:** Чтобы в консоли отображались цвета вместо кодов `[31m`, убедитесь, что в настройках включена поддержка ANSI (`Window -> Preferences -> Run/Debug -> Console -> ANSI Support` или установлен плагин **ANSI Escape in Console** из Eclipse Marketplace).

---

## Полный справочник методов (v1.0.0)

### 1. Вывод текста и оформление

| Метод | Описание | Пример вызова |
| :--- | :--- | :--- |
| `line(txt)` | Выводит строку с переносом (аналог `println`) | `line("Привет, мир!");` |
| `say(txt)` | Выводит текст без переноса строки (аналог `print`) | `say("Загрузка...");` |
| `colorLine(color, txt)` | Выводит текст выбранным ANSI-цветом и сбрасывает цвет | `colorLine(GREEN, "Успех!");` |
| `name(num, rc, go)` | Рисует заголовок, обрамлённый линией из символов `rc` длины `num` | `name(20, '=', "МЕНЮ");` |
| `titles()` | Выводит информацию о библиотеке и авторе | `titles();` |

**Доступные константы цветов:** `RED`, `GREEN`, `YELLOW`, `BLUE`, `PURPLE`, `CYAN`, `RESET`.

### 2. Анимация и игровые элементы

| Метод | Описание | Пример вызова |
| :--- | :--- | :--- |
| `sleep(ms)` | Ставит программу на паузу на `ms` миллисекунд без `try-catch` | `sleep(1000);` |
| `typewriter(txt, ms)` | Печатает текст по буквам с задержкой `ms` | `typewriter("Привет...", 40);` |
| `ColorTypeWriter(color, txt, ms)` | Цветной эффект печатной машинки | `ColorTypeWriter(CYAN, "Взлом...", 30);` |
| `hpBar(name, hp, maxHp)` | Рисует шкалу здоровья (автоматически краснеет при <= 30% HP) | `hpBar("Герой", 25, 100);` |
| `cat(say)` | Рисует ASCII-кота с речевым облаком | `cat("Мяу! Удачи в бою!");` |
| `dog(say)` | Рисует ASCII-пса с речевым облаком | `dog("Гав! Враг близко!");` |

### 3. Ввод данных, меню и случайные числа

| Метод | Описание | Пример вызова |
| :--- | :--- | :--- |
| `input(prompt)` | Выводит подсказку и считывает строку с клавиатуры | `String name = input("Имя: ");` |
| `inputInt(prompt)` | Безопасный ввод целого числа (не падает при вводе букв) | `int age = inputInt("Возраст: ");` |
| `menu(title, options...)` | Создаёт нумерованное меню и возвращает номер выбранного пункта | `int c = menu("Меню", "Игра", "Выход");` |
| `randomInt(max)` | Возвращает случайное целое число от `0` до `max - 1` | `int r = randomInt(10);` |
| `chance(percent)` | Возвращает `true` с заданной вероятностью в процентах | `if (chance(25)) { ... }` |

---

## Быстрый пример: мини-игра в 15 строк

```java
import static MyKit.DJDK.*;

public class DemoGame {
    public static void main(String[] args) {
        titles();
        String player = input("Введи имя героя: ");
        ColorTypeWriter(CYAN, "Добро пожаловать, " + player + "!", 35);

        int choice = menu("ТВОИ ДЕЙСТВИЯ", "Атаковать босса", "Позвать на помощь Пса");
        hpBar("Тёмный Кот", 30, 100);

        if (choice == 1 && chance(50)) {
            colorLine(GREEN, "Критическое попадание!");
            cat("Мяу... Это было больно!");
        } else {
            dog("Гав! Я прикрою тебя!");
        }
    }
}
```

---

## Планы развития
* **DJDK Console Edition 1.1.0** — работа с файлами в одну строку, таймеры и расширение строковых утилит.
* **DJDK Swing Edition 1.0.0** — отдельная редакция для создания оконных приложений на Java Swing без громоздкого шаблонного кода.

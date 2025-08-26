# RunnerGame - One-Button Runner на LibGDX

## 📋 Описание проекта

**RunnerGame** - это пошаговая реализация минимального раннера (one-button runner) на фреймворке LibGDX. Проект разрабатывается с использованием Java 17/21 и Gradle, где каждый шаг должен компилироваться и запускаться без ошибок.

## 🎯 Цель проекта

Создание полнофункционального раннера с пошаговой реализацией, где после каждого шага проект компилируется и запускается командой Gradle.

## 🏗️ Архитектура проекта

```
TrueRunner/
├── core/                           # Основная логика игры
│   └── src/main/java/dev/ruslan/runner/
│       ├── RunnerGame.java         # Главный класс игры
│       ├── actors/
│       │   └── Player.java         # Модель игрока
│       ├── screens/
│       │   └── PlayScreen.java     # Основной игровой экран
│       └── utils/
│           └── Constants.java      # Константы игры
├── lwjgl3/                         # Desktop платформа (LWJGL3)
│   └── src/main/java/dev/ruslan/runner/lwjgl3/
│       └── Lwjgl3Launcher.java     # Запуск приложения
└── assets/                         # Ресурсы игры
```

## 🚀 ШАГ 1: PlayScreen + игрок + земля (визуализация)

### ✅ Что было реализовано

#### 1. **Constants.java** - Константы игры
```java
public class Constants {
    // Разрешение экрана
    public static final int VIEWPORT_WIDTH = 1280;
    public static final int VIEWPORT_HEIGHT = 720;
    
    // Размеры игрока
    public static final float PLAYER_WIDTH = 50f;
    public static final float PLAYER_HEIGHT = 50f;
    
    // Высота земли
    public static final float GROUND_HEIGHT = 40f;
    
    // Начальная позиция игрока
    public static final float PLAYER_START_X = 100f;
    public static final float PLAYER_START_Y = GROUND_HEIGHT;
}
```

**Назначение**: Централизованное хранение всех констант игры для легкого изменения параметров.

#### 2. **Player.java** - Модель игрока
```java
public class Player {
    private float x, y, width, height;  // Позиция и размеры
    private float vx, vy;               // Скорость по осям
    
    public void update(float deltaTime) {
        // Обновление позиции на основе скорости
        x += vx * deltaTime;
        y += vy * deltaTime;
        
        // Ограничение игрока землей
        if (y < Constants.GROUND_HEIGHT) {
            y = Constants.GROUND_HEIGHT;
            vy = 0f;
        }
    }
}
```

**Назначение**: 
- Хранение состояния игрока (позиция, размеры, скорость)
- Логика обновления позиции с учетом времени
- Ограничение движения игрока землей

#### 3. **PlayScreen.java** - Основной игровой экран
```java
public class PlayScreen implements Screen {
    private OrthographicCamera camera;
    private Viewport viewport;
    private ShapeRenderer shapeRenderer;
    private Player player;
    
    @Override
    public void render(float delta) {
        update(delta);
        ScreenUtils.clear(0.2f, 0.2f, 0.2f, 1f);
        
        camera.update();
        shapeRenderer.setProjectionMatrix(camera.combined);
        
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        
        // Отрисовка земли (зеленый прямоугольник)
        shapeRenderer.setColor(Color.GREEN);
        shapeRenderer.rect(0, 0, Constants.VIEWPORT_WIDTH, Constants.GROUND_HEIGHT);
        
        // Отрисовка игрока (синий квадрат)
        shapeRenderer.setColor(Color.BLUE);
        shapeRenderer.rect(player.getX(), player.getY(), player.getWidth(), player.getHeight());
        
        shapeRenderer.end();
    }
}
```

**Назначение**:
- Управление игровым экраном и рендерингом
- Настройка камеры с FitViewport для правильного масштабирования
- Отрисовка игровых объектов с помощью ShapeRenderer
- Обновление игровой логики

#### 4. **RunnerGame.java** - Главный класс игры
```java
public class RunnerGame extends Game {
    @Override
    public void create() {
        setScreen(new PlayScreen());
    }
}
```

**Назначение**: Точка входа в игру, устанавливает PlayScreen как стартовый экран.

#### 5. **Lwjgl3Launcher.java** - Обновлен для запуска
```java
// Изменено с Main на RunnerGame
return new Lwjgl3Application(new RunnerGame(), getDefaultConfiguration());

// Размер окна изменен на 1280x720
configuration.setWindowedMode(1280, 720);
```

### 🎨 Визуальные элементы

- **Игрок**: Синий квадрат 50×50 пикселей, позиция (100, 40)
- **Земля**: Зеленый прямоугольник по всей ширине экрана, высота 40px
- **Фон**: Темно-серый цвет (0.2f, 0.2f, 0.2f, 1f)
- **Разрешение**: 1280×720 пикселей

### 🔧 Технические особенности

#### Камера и Viewport
- **OrthographicCamera**: 2D камера для отображения игрового мира
- **FitViewport**: Автоматическое масштабирование для сохранения пропорций
- **Центрирование**: Камера центрирована на середине экрана

#### Рендеринг
- **ShapeRenderer**: Для отрисовки простых геометрических фигур
- **ShapeType.Filled**: Залитые фигуры для лучшей видимости
- **Проекционная матрица**: Правильное позиционирование объектов

#### Управление ресурсами
- **dispose()**: Корректное освобождение ресурсов ShapeRenderer
- **Screen интерфейс**: Полная реализация всех методов жизненного цикла

## 🚀 Запуск проекта

### Требования
- **JDK**: 17 или 21
- **Gradle**: Wrapper включен в проект
- **LibGDX**: Версия 1.13.1 (автоматически загружается)

### Команды запуска

**Windows:**
```bash
.\gradlew.bat :lwjgl3:run
```

**Linux/macOS:**
```bash
./gradlew :lwjgl3:run
```

### Результат запуска
```
BUILD SUCCESSFUL in 1m 21s
5 actionable tasks: 1 executed, 4 up-to-date
```

## ✅ Definition of Done (DoD)

- [x] **Компиляция**: Проект компилируется без ошибок
- [x] **Запуск**: Приложение открывается в окне 1280×720
- [x] **PlayScreen**: Используется как стартовый экран
- [x] **Камера**: OrthographicCamera с FitViewport настроена
- [x] **Игрок**: Синий квадрат 50×50 отрисован
- [x] **Земля**: Зеленый прямоугольник отрисован
- [x] **ShapeRenderer**: Используется для рендеринга
- [x] **Ресурсы**: Корректно освобождаются в dispose()
- [x] **Структура**: Все классы в пакете `dev.ruslan.runner`
- [x] **Код**: Полностью реализован, без TODO или плейсхолдеров

## 📁 Структура файлов

### Созданные файлы:
1. `core/src/main/java/dev/ruslan/runner/utils/Constants.java`
2. `core/src/main/java/dev/ruslan/runner/actors/Player.java`
3. `core/src/main/java/dev/ruslan/runner/screens/PlayScreen.java`
4. `core/src/main/java/dev/ruslan/runner/RunnerGame.java`

### Измененные файлы:
1. `lwjgl3/src/main/java/dev/ruslan/runner/lwjgl3/Lwjgl3Launcher.java`

## 🎮 Что видит пользователь

При запуске приложения открывается окно с:
- **Темно-серым фоном**
- **Зеленой полосой земли** внизу экрана (высота 40px)
- **Синим квадратом игрока** (50×50px) над землей в позиции (100, 40)

## 🚀 ШАГ 2: Прыжок (одна кнопка — Space) + гравитация

### ✅ Что было реализовано

#### 1. **Constants.java** - Добавлены константы физики
```java
// Физика
public static final float GRAVITY = -800f; // гравитация (пиксели/сек²)
public static final float JUMP_VELOCITY = 400f; // скорость прыжка (пиксели/сек)
```

**Назначение**: 
- **GRAVITY**: Отрицательное значение для притяжения игрока к земле
- **JUMP_VELOCITY**: Положительное значение для начальной скорости прыжка вверх
- Значения подобраны для реалистичной физики (игрок подпрыгивает на ~100 пикселей)

#### 2. **Player.java** - Реализована физика прыжка и гравитации

**Добавленные поля:**
```java
private boolean isOnGround; // находится ли игрок на земле
```

**Обновленный метод update():**
```java
public void update(float deltaTime) {
    // Применение гравитации
    vy += Constants.GRAVITY * deltaTime;
    
    // Обновление позиции на основе скорости
    x += vx * deltaTime;
    y += vy * deltaTime;
    
    // Проверка касания земли
    if (y <= Constants.GROUND_HEIGHT) {
        y = Constants.GROUND_HEIGHT;
        vy = 0f;
        isOnGround = true;
    } else {
        isOnGround = false;
    }
}
```

**Новый метод jump():**
```java
public void jump() {
    if (isOnGround) {
        vy = Constants.JUMP_VELOCITY;
        isOnGround = false;
    }
}
```

**Ключевые особенности:**
- **Гравитация**: Применяется каждый кадр, увеличивая скорость падения
- **Проверка земли**: Игрок может прыгать только когда касается земли
- **Состояние isOnGround**: Отслеживает, может ли игрок прыгать
- **Физика**: Реализована без Box2D, через простые float-вычисления

#### 3. **PlayScreen.java** - Добавлена обработка ввода

**Добавленный импорт:**
```java
import com.badlogic.gdx.Input;
```

**Обновленный метод update():**
```java
private void update(float deltaTime) {
    // Обработка ввода - прыжок по нажатию Space
    if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
        player.jump();
    }
    
    // Обновление логики игрока
    player.update(deltaTime);
}
```

**Особенности обработки ввода:**
- **isKeyJustPressed()**: Срабатывает только при нажатии, не при удержании
- **Input.Keys.SPACE**: Обработка клавиши пробел
- **Порядок вызовов**: Сначала обработка ввода, затем обновление физики

### 🎮 Игровая механика

#### Физика прыжка
1. **Начальное состояние**: Игрок стоит на земле (`isOnGround = true`)
2. **Нажатие Space**: Устанавливается `vy = 400` (скорость вверх)
3. **Полет вверх**: Гравитация замедляет движение (`vy` уменьшается)
4. **Пик прыжка**: `vy = 0` (момент остановки)
5. **Падение**: Гравитация ускоряет падение (`vy` становится отрицательным)
6. **Приземление**: Игрок касается земли, `vy = 0`, `isOnGround = true`

#### Ограничения
- **Прыжок только с земли**: Нельзя прыгать в воздухе
- **Одно нажатие = один прыжок**: Повторные нажатия игнорируются в воздухе
- **Реалистичная физика**: Гравитация работает постоянно

### 🔧 Технические детали

#### Значения констант
- **GRAVITY = -800**: Отрицательное значение для притяжения вниз
- **JUMP_VELOCITY = 400**: Начальная скорость прыжка вверх
- **Высота прыжка**: ~100 пикселей (рассчитывается по формуле физики)

#### Алгоритм физики
```java
// Каждый кадр (60 FPS = ~0.016 сек):
vy += GRAVITY * deltaTime;  // Применение гравитации
y += vy * deltaTime;        // Обновление позиции
```

#### Проверка коллизий
```java
if (y <= Constants.GROUND_HEIGHT) {
    y = Constants.GROUND_HEIGHT;  // Фиксация на земле
    vy = 0f;                      // Остановка падения
    isOnGround = true;            // Разрешение прыжка
}
```

### 🎯 Результат запуска

**Команда запуска:**
```bash
.\gradlew.bat :lwjgl3:run
```

**Вывод терминала:**
```
BUILD SUCCESSFUL in 30s
5 actionable tasks: 1 executed, 4 up-to-date
```

**Игровой процесс:**
- Игрок стоит на зеленой земле (синий квадрат)
- При нажатии **Space** игрок подпрыгивает вверх
- Гравитация тянет игрока вниз
- Игрок приземляется на землю и может прыгать снова
- Прыжки возможны только когда игрок на земле

### ✅ Definition of Done (DoD) - ШАГ 2

- [x] **Прыжок по Space**: Обработка ввода реализована
- [x] **Гравитация**: Применяется каждый кадр
- [x] **Прыжок только с земли**: Проверка `isOnGround`
- [x] **Реалистичная физика**: Без Box2D, через float-вычисления
- [x] **Приземление**: Игрок корректно останавливается на земле
- [x] **Компиляция**: Проект собирается без ошибок
- [x] **Запуск**: Игра работает и реагирует на ввод
- [x] **Код**: Полностью реализован, без TODO или плейсхолдеров

### 📁 Измененные файлы

1. **`core/src/main/java/dev/ruslan/runner/utils/Constants.java`**
   - Добавлены константы `GRAVITY` и `JUMP_VELOCITY`

2. **`core/src/main/java/dev/ruslan/runner/actors/Player.java`**
   - Добавлено поле `isOnGround`
   - Обновлен метод `update()` с гравитацией
   - Добавлен метод `jump()`
   - Добавлен геттер `isOnGround()`

3. **`core/src/main/java/dev/ruslan/runner/screens/PlayScreen.java`**
   - Добавлен импорт `Input`
   - Обновлен метод `update()` с обработкой Space

### 🎮 Что видит пользователь

- **Игрок стоит на земле** (синий квадрат на зеленой полосе)
- **Нажатие Space** → игрок подпрыгивает вверх
- **Полет** → игрок поднимается, затем падает под действием гравитации
- **Приземление** → игрок останавливается на земле
- **Повторные прыжки** → возможны только когда игрок на земле

### 🔄 Следующие шаги

Проект готов к следующему этапу разработки. Возможные направления:
- Добавление препятствий (преграды, которые нужно перепрыгивать)
- Система подсчета очков
- Увеличение скорости игры со временем
- Анимации и улучшенная графика
- Звуковые эффекты
- Меню и экраны

## 📝 Примечания

- Все константы вынесены в отдельный класс для легкой настройки
- Код написан с учетом принципов SOLID
- Используется правильная архитектура LibGDX с разделением на экраны
- Проект готов к расширению функциональности

---

**Статус**: ✅ ШАГ 2 ЗАВЕРШЕН УСПЕШНО  
**Версия**: 2.0.0  
**LibGDX**: 1.13.1  
**Java**: 17/21  
**Функциональность**: Прыжки + гравитация реализованы
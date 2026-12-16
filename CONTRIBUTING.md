# Конвенція коду та правила розробки (TasteIt)

## 1. Стиль коду (Kotlin & Jetpack Compose)
- Дотримуємося офіційного **Kotlin Coding Conventions** та правил Android Studio.
- Відступи: **4 пробіли**, без табуляції; максимальна довжина рядка — **120 символів**.
- Іменування:
  - Класи, `object`, `enum`, `@Composable`-функції: `PascalCase` (наприклад, `SwipeScreen`, `FoodLocalStore`).
  - Звичайні функції, змінні, властивості: `camelCase` (наприклад, `getTodaySwipedDishIds`).
  - Константи (`const val`): `UPPER_SNAKE_CASE` (наприклад, `PREFS_NAME`).
  - Ресурси (`res/`): `snake_case` з префіксом типу (`ic_heart.xml`, `cat_pizza.png`).

## 2. Архітектура та структура пакетів
- `domain/`  — чисті бізнес-моделі (`Dish`, `Place`, `AppLanguage`), винятки та інтерфейси репозиторіїв без залежностей від Android UI.
- `data/` — реалізація сховищ (`FoodLocalStore`), мережеві клієнти (`MealDbApiClient`), переклад (`GoogleTranslationService`) та репозиторій (`FoodRepositoryImpl`).
- `ui/` — екрани Jetpack Compose, ViewModel, теми, локалізація (`AppStrings`) та допоміжні функції.

## 3. Документування коду (KDoc)
- Усі публічні класи, інтерфейси, моделі даних та нетривіальні методи мають містити `KDoc`-коментарі (`/** ... */`) українською мовою.
- Для складних методів вказуємо призначення параметрів (`@param`) та результат (`@return`).

## 4. Гілки, коміти та Pull Request
- Кожна задача з Jira виконується в окремій гілці з ключем задачі (наприклад, `feature/TAS-45-code-convention`).
- Зміни вливаються у `master` виключно через Pull Request після рев'ю іншим учасником команди (без самосхвалення) та успішного проходження **Android CI** (`testDebugUnitTest`, `lintDebug`, `assembleDebug`).
- Після злиття робоча гілка видаляється.

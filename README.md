# Лабораторная работа №6: Жизненный цикл. Архитектурные компоненты

**Выполнила:** Симоненко Регина, группа ФИТ-241

## Состав работы

В ветке представлены проекты по лабораторной работе №6:

1. **ActivityLifecycle** — исследование жизненного цикла `Activity` и логирование вызовов (`onCreate`, `onStart`, `onResume`, `onPause`, `onStop`, `onRestart`, `onDestroy`) при запуске, сворачивании и повороте экрана[cite: 12, 13].
2. **ArtSpaceApp** — галерея изображений на Jetpack Compose с выносом состояния в UI-класс, `MutableStateFlow` / `asStateFlow()` и паттерном UDF[cite: 12, 13].
3. **DessertClicker** — приложение с доработкой управления состоянием через `ViewModel` по аналогии с `ArtSpaceApp`[cite: 12, 13].
4. **Unscramble** — игра по расшифровке слов с `GameViewModel`, `GameUiState` и unit-тестами (`GameViewModelTest`), включая проверки пути ошибки, инициализации, пропуска слова и завершения игры[cite: 12, 13].

## Проверка сборки и тестов

Каждый проект открывается в Android Studio отдельно и имеет собственный Gradle Wrapper:

```bash
cd Unscramble
./gradlew :app:testDebugUnitTest

cd ../ArtSpaceApp
./gradlew :app:assembleDebug
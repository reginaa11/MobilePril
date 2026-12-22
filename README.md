# Лабораторная работа №5: Взаимодействие с UI и состоянием. Тесты

**Выполнила:** Симоненко Регина, группа ФИТ-241

## Содержание проекта

В репозитории находятся два отдельных Android-проекта на Jetpack Compose:

1. **TipTime** — калькулятор чаевых:
    - Ввод суммы счёта и процента чаевых (`KeyboardType.Number`, `ImeAction.Next` / `ImeAction.Done`).
    - Переключатель округления суммы чаевых вверх (`Switch`).
    - Поднятие состояния (state hoisting) из `EditNumberField` в `TipTimeLayout`.
    - Автоматизированные тесты:
        - Unit-тест: `TipTime/app/src/test/java/com/example/tiptime/TipCalculatorTests.kt`
        - UI-тест: `TipTime/app/src/androidTest/java/com/example/tiptime/TipUITests.kt`

2. **ArtSpaceApp** — галерея изображений:
    - Переключение между картинами кнопками `Previous` и `Next` с использованием конструкции `when`.
    - Изображения находятся в `ArtSpaceApp/app/src/main/res/drawable-nodpi/`.
    - Поддержка широкого формата экрана.

## Запуск и проверка

Каждый проект (`TipTime` и `ArtSpaceApp`) содержит собственную конфигурацию Gradle и открывается в Android Studio как отдельный проект.

```bash
# Сборка ArtSpaceApp
cd ArtSpaceApp
./gradlew :app:assembleDebug

# Запуск unit-тестов TipTime
cd ../TipTime
./gradlew :app:testDebugUnitTest
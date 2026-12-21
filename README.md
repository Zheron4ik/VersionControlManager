# VersionControlManager

Библиотека менеджера контроля версий. Спосбна взаимодействовать только с одним файлом. Имеет [консольное Demo](https://github.com/Zheron4ik/VersionControlManagerDemo)
## Требования
JDK 21+, Maven 3.9+.

## Сборка и установка в локальный репозиторий
    mvn clean install

## Тесты
    mvn test

## API
Commit — неизменяемая запись (номер, сообщение, момент).
Repository — init, commit, log, checkout; история в .vcs/history.txt,
снимки в .vcs/N.snapshot.

## Координаты
ru.vsu.cs.oop26.g41.popov_g_a.version_control_manager:VersionControlManager:1.0-SNAPSHOT

## Тесты
    mvn test   (JUnit 5, изолированные @TempDir)


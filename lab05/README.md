# Лабораторная работа 5: файлы, исключения и валидация

Условие: [`assignments/lab05-files-validation.md`](../assignments/lab05-files-validation.md).

Из корня репозитория запустите тесты:

```powershell
.\mvnw.cmd -pl lab05 test
```

Основной код находится в `src/main/java/edu/course/lab05/`, тесты — в `src/test/java/edu/course/lab05/`.

## Демонстрация

Из корня репозитория запустите:

```powershell
java -cp lab05/target/classes edu.course.lab05.Main
```

По умолчанию программа читает `lab05/samples.txt`. Другой файл можно передать первым аргументом:

```powershell
java -cp lab05/target/classes edu.course.lab05.Main путь/к/файлу.txt
```

Файл должен иметь заголовок `id;label;source;featureCount;status`. Допустимые статусы: `NEW`, `READY`. Ошибки отдельных строк выводятся отдельно, корректные записи продолжают загружаться.

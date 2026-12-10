# Практическая работа № 6 по Java

Калмыкова В.К., УИБО-03-24

В IntelliJ IDEA откройте модуль `practice-06.iml` и выберите JDK 21. Из терминала в папке практики:

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/practice06/*.java
java -cp out practice06.CollectionsDemo
```

`CollectionsDemo` запускает три задания первой части без ввода. Итоговый `ArrayList` содержит Тулу, Псков и Пермь, в `LinkedList` остаются «Вторая» и «Третья», собственный список после вставки, замены, удаления и сортировки содержит `[3, 5, 7, 8, 14, 24]`.

Все задания второй части запускаются классом `practice06.FileDemo`. В IntelliJ укажите команду и путь в Program arguments. В терминале можно проверить операции по очереди:

```bash
printf 'Первая запись\n' | java -cp out practice06.FileDemo write out/notes.txt
java -cp out practice06.FileDemo read out/notes.txt
printf 'Новый текст\n' | java -cp out practice06.FileDemo replace out/notes.txt
printf 'Дополнение\n' | java -cp out practice06.FileDemo append out/notes.txt
java -cp out practice06.FileDemo read out/notes.txt
```

Первое чтение показывает «Первая запись». После замены и добавления в файле остаются две строки «Новый текст» и «Дополнение». Для `write` укажите новый путь. Для `read`, `replace` и `append` нужен существующий файл.

[Отчёт ПР6](Otchet_PR6_Kalmykova.docx)

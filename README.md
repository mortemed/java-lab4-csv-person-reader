"Таков закон безжалостной игры.

Не люди умирают, а миры.

Людей мы помним, грешных и земных.

**А что мы знали, в сущности, о них?**" 

Евг. Евтушенко

А у меня есть ответ на этот вопрос: о них мы знали ID, имя, пол, подразделение, зарплата и дата рождения :D

# Лабораторная работа №4 — Чтение данных из CSV-файла

## Задание

Дан CSV-файл, который содержит информацию о людях.

Необходимо считать данные о людях из файла в список.

В этой задаче нужно пользоваться встроенными Java-коллекциями.

Для работы с CSV-файлом использовали библиотеку OpenCSV.

На выходе должен получиться объект типа `List`, в котором находятся сущности "Человек" из файла.

## Структура CSV-файла

Файл `foreign_names.csv` содержит данные в формате:

```text
id;name;gender;BirtDate;Division;Salary
28281;Aahan;Male;15.05.1970;I;4800
28282;Aala;Female;07.02.1983;J;2600
```

Разделитель колонок: ";"

## Сущность Person

Класс Person содержит поля:

id — ID человека;

name — имя;

gender — пол;

division — подразделение;

salary — зарплата;

birthDate — дата рождения.

### Сущность Division

Класс Division содержит поля:

id — ID подразделения;

name — название подразделения.

**ID подразделения генерируется в программе.**

Если несколько людей относятся к одному подразделению, для них используется один и тот же объект Division.

## Реализация

Для чтения CSV используется библиотека OpenCSV.

Файл foreign_names.csv расположен в папке:

```
src/main/resources
```

Чтение выполняется через classpath:

```
getClass().getClassLoader().getResourceAsStream(csvFilePath)
```

Метод чтения возвращает:
```
List<Person>
```

Т. E. программа не просто выводит строки CSV на экран, а создаёт список объектов Person.

## Основные классы

Main.java - Консольный запуск программы.

Person.java - Сущность человека.

Division.java - Сущность подразделения.

Gender.java - Enum для пола человека.

CsvPersonReader.java - Класс для чтения CSV-файла и создания списка людей.

CsvPersonReadException.java - Исключение для ошибок чтения CSV.

## Структура проекта

```
src/main/java/ru/vsu/polichnoy/lab4/Main.java
src/main/java/ru/vsu/polichnoy/lab4/Person.java
src/main/java/ru/vsu/polichnoy/lab4/Division.java
src/main/java/ru/vsu/polichnoy/lab4/Gender.java
src/main/java/ru/vsu/polichnoy/lab4/CsvPersonReader.java
src/main/java/ru/vsu/polichnoy/lab4/CsvPersonReadException.java

src/main/resources/foreign_names.csv

src/test/java/ru/vsu/polichnoy/lab4/DivisionTest.java
src/test/java/ru/vsu/polichnoy/lab4/PersonTest.java
src/test/java/ru/vsu/polichnoy/lab4/CsvPersonReaderTest.java

src/test/resources/test_people.csv
```

## Используемые технологии
* Java 17 compatibility;
* JDK 21;
* Maven;
* OpenCSV;
* JUnit 5;
* Git.


## Запуск тестов
```
mvn clean test
```

## Запуск программы

    mvn exec:java #с ума сойти можно было просто поставить таб для кода

После запуска программа считывает файл foreign_names.csv из ресурсов и выводит:

* количество считанных людей;

* первые несколько записей.

* Unit-тесты

В проекте есть unit-тесты на JUnit 5.

Тестами проверяются:

* создание Division;
* создание Person;
* преобразование пола из CSV;
* чтение CSV-файла;
* создание списка List<Person>;
* корректность полей первого человека;
* переиспользование одного объекта Division для одинаковых подразделений;
* ошибка при отсутствии файла.

Автор: Даниил Поличной
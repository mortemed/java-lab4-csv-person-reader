package ru.vsu.polichnoy.lab4;

import java.util.List;

/**
 * Консольная программа для чтения списка людей из CSV-файла.
 */
public class Main {

    private static final String CSV_FILE_PATH = "foreign_names.csv";
    private static final int PREVIEW_COUNT = 10;

    public static void main(String[] args) {
        CsvPersonReader reader = new CsvPersonReader();

        try {
            List<Person> people = reader.readPeople(CSV_FILE_PATH);

            System.out.println("Лабораторная работа №4");
            System.out.println("Чтение списка людей из CSV-файла");
            System.out.println();

            System.out.println("Файл: " + CSV_FILE_PATH);
            System.out.println("Количество считанных людей: " + people.size());
            System.out.println();

            printPreview(people);
        } catch (CsvPersonReadException exception) {
            System.out.println("Ошибка чтения CSV-файла: " + exception.getMessage());
        }
    }

    private static void printPreview(List<Person> people) {
        System.out.println("Первые записи:");

        int count = Math.min(PREVIEW_COUNT, people.size());

        for (int i = 0; i < count; i++) {
            System.out.println(people.get(i));
        }
    }
}
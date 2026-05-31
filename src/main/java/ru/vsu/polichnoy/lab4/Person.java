package ru.vsu.polichnoy.lab4;

import java.time.LocalDate;

/**
 * Человек, считанный из CSV-файла.
 */
public class Person {

    private final int id;
    private final String name;
    private final Gender gender;
    private final Division division;
    private final int salary;
    private final LocalDate birthDate;

    /**
     * Создаёт объект человека.
     *
     * @param id идентификатор человека
     * @param name имя человека
     * @param gender пол
     * @param division подразделение
     * @param salary зарплата
     * @param birthDate дата рождения
     */
    public Person(int id, String name, Gender gender, Division division, int salary, LocalDate birthDate) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID человека должен быть положительным");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя человека не должно быть пустым");
        }

        if (gender == null) {
            throw new IllegalArgumentException("Пол не должен быть null");
        }

        if (division == null) {
            throw new IllegalArgumentException("Подразделение не должно быть null");
        }

        if (salary < 0) {
            throw new IllegalArgumentException("Зарплата не может быть отрицательной");
        }

        if (birthDate == null) {
            throw new IllegalArgumentException("Дата рождения не должна быть null");
        }

        this.id = id;
        this.name = name;
        this.gender = gender;
        this.division = division;
        this.salary = salary;
        this.birthDate = birthDate;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Gender getGender() {
        return gender;
    }

    public Division getDivision() {
        return division;
    }

    public int getSalary() {
        return salary;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", gender=" + gender +
                ", division=" + division +
                ", salary=" + salary +
                ", birthDate=" + birthDate +
                '}';
    }
}
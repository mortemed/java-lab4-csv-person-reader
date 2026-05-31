package ru.vsu.polichnoy.lab4;

/**
 * Подразделение, к которому относится человек.
 */
public class Division {

    private final int id;
    private final String name;

    /**
     * Создаёт подразделение.
     *
     * @param id идентификатор подразделения
     * @param name название подразделения
     */
    public Division(int id, String name) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID подразделения должен быть положительным");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название подразделения не должно быть пустым");
        }

        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Division{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
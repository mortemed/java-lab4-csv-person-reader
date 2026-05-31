package ru.vsu.polichnoy.lab4;

/**
 * Пол человека. (зачем мне пол человека, мне целый нужен)
 */
public enum Gender {

    MALE,
    FEMALE;

    /**
     * Преобразует строковое значение из CSV-файла в значение enum.
     *
     * @param value строковое значение пола
     * @return значение Gender
     */
    public static Gender fromCsvValue(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Пол не должен быть null");
        }

        return switch (value.trim()) {
            case "Male" -> MALE;
            case "Female" -> FEMALE;
            default -> throw new IllegalArgumentException("Неизвестное значение пола: " + value);
        };
    }
}
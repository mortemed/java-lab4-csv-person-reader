package ru.vsu.polichnoy.lab4;

/**
 * Исключение, возникающее при ошибке чтения CSV-файла с людьми.
 */
public class CsvPersonReadException extends RuntimeException {

    /**
     * Создаёт исключение с сообщением.
     *
     * @param message описание ошибки
     */
    public CsvPersonReadException(String message) {
        super(message);
    }

    /**
     * Создаёт исключение с сообщением и исходной причиной.
     *
     * @param message описание ошибки
     * @param cause исходное исключение
     */
    public CsvPersonReadException(String message, Throwable cause) {
        super(message, cause);
    }
}
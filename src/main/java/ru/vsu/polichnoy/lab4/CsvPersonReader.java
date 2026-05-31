package ru.vsu.polichnoy.lab4;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import com.opencsv.CSVParser;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReaderBuilder;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Читает список людей из CSV-файла.
 * <p>
 * Файл загружается из ресурсов проекта. Для чтения CSV используется библиотека OpenCSV.
 */
public class CsvPersonReader {

    private static final char SEPARATOR = ';';
    private static final int EXPECTED_COLUMN_COUNT = 6;

    private static final int ID_INDEX = 0;
    private static final int NAME_INDEX = 1;
    private static final int GENDER_INDEX = 2;
    private static final int BIRTH_DATE_INDEX = 3;
    private static final int DIVISION_INDEX = 4;
    private static final int SALARY_INDEX = 5;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private final Map<String, Division> divisionsByName;
    private int nextDivisionId;

    /**
     * Создаёт объект для чтения CSV-файла.
     */
    public CsvPersonReader() {
        this.divisionsByName = new HashMap<>();
        this.nextDivisionId = 1;
    }

    /**
     * Читает людей из CSV-файла, расположенного в resources.
     *
     * @param csvFilePath путь к CSV-файлу внутри resources
     * @return список людей, считанных из файла
     * @throws CsvPersonReadException если файл не найден или строка CSV содержит ошибку
     */
    public List<Person> readPeople(String csvFilePath) {
        if (csvFilePath == null || csvFilePath.isBlank()) {
            throw new IllegalArgumentException("Путь к CSV-файлу не должен быть пустым");
        }

        try (
                InputStream inputStream = getClass().getClassLoader().getResourceAsStream(csvFilePath);
                CSVReader reader = createReader(inputStream, csvFilePath)
        ) {
            return readPeopleFromReader(reader);
        } catch (IOException | CsvValidationException exception) {
            throw new CsvPersonReadException("Ошибка при чтении CSV-файла: " + csvFilePath, exception);
        }
    }

    private CSVReader createReader(InputStream inputStream, String csvFilePath) throws FileNotFoundException {
        if (inputStream == null) {
            throw new FileNotFoundException(csvFilePath);
        }

        CSVParser parser = new CSVParserBuilder()
                .withSeparator(SEPARATOR)
                .build();

        return new CSVReaderBuilder(new InputStreamReader(inputStream))
                .withCSVParser(parser)
                .build();
    }

    private List<Person> readPeopleFromReader(CSVReader reader) throws IOException, CsvValidationException {
        List<Person> people = new ArrayList<>();

        String[] line = reader.readNext();

        if (line == null) {
            return people;
        }

        int lineNumber = 1;

        while ((line = reader.readNext()) != null) {
            lineNumber++;
            people.add(parsePerson(line, lineNumber));
        }

        return people;
    }

    private Person parsePerson(String[] line, int lineNumber) {
        if (line.length != EXPECTED_COLUMN_COUNT) {
            throw new CsvPersonReadException(
                    "Некорректное количество колонок в строке " + lineNumber +
                            ": ожидалось " + EXPECTED_COLUMN_COUNT + ", получено " + line.length
            );
        }

        try {
            int id = parseInt(line[ID_INDEX], "ID", lineNumber);
            String name = parseString(line[NAME_INDEX], "имя", lineNumber);
            Gender gender = Gender.fromCsvValue(line[GENDER_INDEX]);
            LocalDate birthDate = parseDate(line[BIRTH_DATE_INDEX], lineNumber);
            Division division = getOrCreateDivision(line[DIVISION_INDEX]);
            int salary = parseInt(line[SALARY_INDEX], "зарплата", lineNumber);

            return new Person(id, name, gender, division, salary, birthDate);
        } catch (IllegalArgumentException exception) {
            throw new CsvPersonReadException("Ошибка в строке " + lineNumber + ": " + exception.getMessage(), exception);
        }
    }

    private int parseInt(String value, String fieldName, int lineNumber) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException exception) {
            throw new CsvPersonReadException(
                    "Некорректное числовое значение поля " + fieldName +
                            " в строке " + lineNumber + ": " + value,
                    exception
            );
        }
    }

    private String parseString(String value, String fieldName, int lineNumber) {
        if (value == null || value.isBlank()) {
            throw new CsvPersonReadException(
                    "Пустое значение поля " + fieldName + " в строке " + lineNumber
            );
        }

        return value.trim();
    }

    private LocalDate parseDate(String value, int lineNumber) {
        try {
            return LocalDate.parse(value.trim(), DATE_FORMATTER);
        } catch (DateTimeParseException exception) {
            throw new CsvPersonReadException(
                    "Некорректная дата рождения в строке " + lineNumber + ": " + value,
                    exception
            );
        }
    }

    private Division getOrCreateDivision(String divisionName) {
        String normalizedName = divisionName.trim();

        Division existingDivision = divisionsByName.get(normalizedName);

        if (existingDivision != null) {
            return existingDivision;
        }

        Division newDivision = new Division(nextDivisionId, normalizedName);
        divisionsByName.put(normalizedName, newDivision);
        nextDivisionId++;

        return newDivision;
    }
}
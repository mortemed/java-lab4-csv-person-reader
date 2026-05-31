package ru.vsu.polichnoy.lab4;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CsvPersonReaderTest {

    @Test
    void readPeopleShouldReturnListOfPeople() {
        CsvPersonReader reader = new CsvPersonReader();

        List<Person> people = reader.readPeople("test_people.csv");

        assertEquals(3, people.size());
    }

    @Test
    void readPeopleShouldParsePersonFields() {
        CsvPersonReader reader = new CsvPersonReader();

        List<Person> people = reader.readPeople("test_people.csv");

        Person firstPerson = people.get(0);

        assertEquals(1, firstPerson.getId());
        assertEquals("John", firstPerson.getName());
        assertEquals(Gender.MALE, firstPerson.getGender());
        assertEquals("A", firstPerson.getDivision().getName());
        assertEquals(1000, firstPerson.getSalary());
        assertEquals(LocalDate.of(1990, 5, 15), firstPerson.getBirthDate());
    }

    @Test
    void readPeopleShouldReuseDivisionForSameDivisionName() {
        CsvPersonReader reader = new CsvPersonReader();

        List<Person> people = reader.readPeople("test_people.csv");

        Division firstDivision = people.get(0).getDivision();
        Division thirdDivision = people.get(2).getDivision();

        assertSame(firstDivision, thirdDivision);
        assertEquals(firstDivision.getId(), thirdDivision.getId());
    }

    @Test
    void readPeopleShouldGenerateDifferentIdsForDifferentDivisions() {
        CsvPersonReader reader = new CsvPersonReader();

        List<Person> people = reader.readPeople("test_people.csv");

        Division divisionA = people.get(0).getDivision();
        Division divisionB = people.get(1).getDivision();

        assertNotEquals(divisionA.getId(), divisionB.getId());
    }

    @Test
    void readPeopleShouldRejectMissingFile() {
        CsvPersonReader reader = new CsvPersonReader();

        assertThrows(CsvPersonReadException.class, () -> reader.readPeople("missing.csv"));
    }
}
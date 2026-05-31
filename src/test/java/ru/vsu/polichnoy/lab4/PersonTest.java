package ru.vsu.polichnoy.lab4;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    @Test
    void constructorShouldCreatePerson() {
        Division division = new Division(1, "A");

        Person person = new Person(
                28281,
                "Aahan",
                Gender.MALE,
                division,
                4800,
                LocalDate.of(1970, 5, 15)
        );

        assertEquals(28281, person.getId());
        assertEquals("Aahan", person.getName());
        assertEquals(Gender.MALE, person.getGender());
        assertEquals(division, person.getDivision());
        assertEquals(4800, person.getSalary());
        assertEquals(LocalDate.of(1970, 5, 15), person.getBirthDate());
    }

    @Test
    void constructorShouldRejectInvalidArguments() {
        Division division = new Division(1, "A");

        assertThrows(IllegalArgumentException.class,
                () -> new Person(0, "Aahan", Gender.MALE, division, 4800, LocalDate.of(1970, 5, 15)));

        assertThrows(IllegalArgumentException.class,
                () -> new Person(1, "", Gender.MALE, division, 4800, LocalDate.of(1970, 5, 15)));

        assertThrows(IllegalArgumentException.class,
                () -> new Person(1, "Aahan", null, division, 4800, LocalDate.of(1970, 5, 15)));

        assertThrows(IllegalArgumentException.class,
                () -> new Person(1, "Aahan", Gender.MALE, null, 4800, LocalDate.of(1970, 5, 15)));

        assertThrows(IllegalArgumentException.class,
                () -> new Person(1, "Aahan", Gender.MALE, division, -1, LocalDate.of(1970, 5, 15)));

        assertThrows(IllegalArgumentException.class,
                () -> new Person(1, "Aahan", Gender.MALE, division, 4800, null));
    }

    @Test
    void genderShouldBeParsedFromCsvValue() {
        assertEquals(Gender.MALE, Gender.fromCsvValue("Male"));
        assertEquals(Gender.FEMALE, Gender.fromCsvValue("Female"));
    }

    @Test
    void genderShouldRejectUnknownValue() {
        assertThrows(IllegalArgumentException.class, () -> Gender.fromCsvValue("Unknown"));
    }
}
package ru.vsu.polichnoy.lab4;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DivisionTest {

    @Test
    void constructorShouldCreateDivision() {
        Division division = new Division(1, "A");

        assertEquals(1, division.getId());
        assertEquals("A", division.getName());
    }

    @Test
    void constructorShouldRejectInvalidArguments() {
        assertThrows(IllegalArgumentException.class, () -> new Division(0, "A"));
        assertThrows(IllegalArgumentException.class, () -> new Division(1, ""));
        assertThrows(IllegalArgumentException.class, () -> new Division(1, null));
    }
}
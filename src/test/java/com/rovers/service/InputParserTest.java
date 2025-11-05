package com.rovers.service;

import com.rovers.domain.Plateau;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class InputParserTest {

    @Test
    void parsePlateau() {
        String line = "5 5";

        Plateau plateau = new InputParser().parsePlateau(line);

        assertNotNull(plateau);
        assertEquals(5, plateau.width());
        assertEquals(5, plateau.height());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "5", "invalid line"})
    void parseLine_shouldThrowException(String line) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new InputParser().parsePlateau(line));
        assertEquals("Invalid input. The input for a plateau should be: {width} {height}",
                exception.getMessage());
    }

}

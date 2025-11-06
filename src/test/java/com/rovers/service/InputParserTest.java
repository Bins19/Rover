package com.rovers.service;

import com.rovers.domain.Direction;
import com.rovers.domain.Plateau;
import com.rovers.domain.Position;
import com.rovers.domain.Rover;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class InputParserTest {

    @Test
    void parsePlateau() {
        String line = "5 5";

        Plateau plateau = new InputParser().parsePlateau(line, 1);

        assertNotNull(plateau);
        assertEquals(5, plateau.maxX());
        assertEquals(5, plateau.maxY());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "5", "invalid line"})
    void parseLine_shouldThrowException(String line) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new InputParser().parsePlateau(line, 1));
        assertEquals("Line 1 is invalid. The input for a plateau should be: {maxX} {maxY}",
                exception.getMessage());
    }

    @Test
    void parseRover() {
        String line = "3 3 E";

        Rover rover = new InputParser().parseRover(line, 2);

        assertNotNull(rover);
        assertEquals(new Position(3, 3), rover.getPosition());
        assertEquals(Direction.EAST, rover.getDirection());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "3 3 X", "invalid line"})
    void parseRover_shouldThrowException(String line) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new InputParser().parseRover(line, 2));
        assertEquals("Line 2 is invalid. The input for a rover should be: {x} {y} {direction}",
                exception.getMessage());
    }

}

package com.rovers.service;

import com.rovers.domain.Direction;
import com.rovers.domain.Plateau;
import com.rovers.domain.Position;
import com.rovers.domain.Rover;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static com.rovers.service.InputParser.PLATEAU_PARSING_ERROR_MESSAGE;
import static com.rovers.service.InputParser.ROVER_PARSING_ERROR_MESSAGE;
import static org.junit.jupiter.api.Assertions.*;

class InputParserTest {

    @Test
    void parsePlateau() {
        String line = "5 5";

        Plateau plateau = new InputParser().parsePlateau(line);

        assertNotNull(plateau);
        assertEquals(5, plateau.maxX());
        assertEquals(5, plateau.maxY());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "5", "invalid line"})
    void parseLine_shouldThrowException(String line) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new InputParser().parsePlateau(line));
        assertEquals(PLATEAU_PARSING_ERROR_MESSAGE, exception.getMessage());
    }

    @Test
    void parseRover() {
        String line = "3 3 E";

        Rover rover = new InputParser().parseRover(line);

        assertNotNull(rover);
        assertEquals(new Position(3, 3), rover.getPosition());
        assertEquals(Direction.EAST, rover.getDirection());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "3 3 X", "invalid line"})
    void parseRover_shouldThrowException(String line) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new InputParser().parseRover(line));
        assertEquals(ROVER_PARSING_ERROR_MESSAGE, exception.getMessage());
    }

}

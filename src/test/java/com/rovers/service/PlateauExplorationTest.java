package com.rovers.service;

import com.rovers.domain.Direction;
import com.rovers.domain.Position;
import com.rovers.domain.Rover;
import com.rovers.service.navigation.BasicRoverNavigation;
import com.rovers.service.parsing.BasicInputParser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static com.rovers.service.PlateauExploration.INVALID_INPUT;
import static com.rovers.service.PlateauExploration.NO_INPUT;
import static org.junit.jupiter.api.Assertions.*;

class PlateauExplorationTest {

    private PlateauExploration plateauExploration;

    @BeforeEach
    void setUp() {
        plateauExploration = new PlateauExploration(new BasicInputParser(), new BasicRoverNavigation());
    }

    @Test
    void explorePlateau_shouldThrowException_whenInputNull() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> plateauExploration.explorePlateau(null));
        assertEquals(NO_INPUT, exception.getMessage());
    }

    @Test
    void explorePlateau_shouldThrowException_whenInputEmpty() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> plateauExploration.explorePlateau(Collections.emptyList()));
        assertEquals(NO_INPUT, exception.getMessage());
    }

    @Test
    void explorePlateau_shouldThrowException_whenInputInvalid() {
        List<String> lines = List.of(
                "5 5",
                "1 2 N"
        );
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> plateauExploration.explorePlateau(lines));
        assertEquals(INVALID_INPUT, exception.getMessage());
    }

    @Test
    void explorePlateau() {
        List<String> lines = List.of(
                "5 5",
                "1 2 N",
                "LMLMLMLMM",
                "3 3 E",
                "MMRMMRMRRM"
        );

        List<Rover> rovers = plateauExploration.explorePlateau(lines);

        assertNotNull(rovers);
        assertEquals(2, rovers.size());

        assertEquals(new Position(1, 3), rovers.getFirst().getPosition());
        assertEquals(Direction.NORTH, rovers.getFirst().getDirection());

        assertEquals(new Position(5, 1), rovers.getLast().getPosition());
        assertEquals(Direction.EAST, rovers.getLast().getDirection());
    }

}
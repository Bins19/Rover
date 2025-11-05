package com.rovers.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.ArrayDeque;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RoverTest {

    @ParameterizedTest
    @CsvSource({"EAST,NORTH", "NORTH,WEST", "WEST,SOUTH", "SOUTH,EAST"})
    void turnLeft(Direction initialDirection, Direction expectedDirection) {
        Rover rover = new Rover(new Position(0, 0), initialDirection, new ArrayDeque<>());

        rover.turnLeft();
        assertEquals(expectedDirection, rover.getDirection());
    }

    @ParameterizedTest
    @CsvSource({"SOUTH,WEST", "WEST,NORTH", "NORTH,EAST", "EAST,SOUTH"})
    void turnRight(Direction initialDirection, Direction expectedDirection) {
        Rover rover = new Rover(new Position(0, 0), initialDirection, new ArrayDeque<>());

        rover.turnRight();
        assertEquals(expectedDirection, rover.getDirection());
    }

    @Test
    void moveForward_shouldNotMoveOutsidePlateau() {
        Plateau plateau = new Plateau(5, 5);
        Rover rover = new Rover(new Position(1, 0), Direction.NORTH, new ArrayDeque<>());

        rover.moveForward(plateau);

        assertEquals(new Position(1, 0), rover.getPosition());
    }

    @ParameterizedTest
    @CsvSource({"1,1,NORTH,1,0", "1,0,EAST,2,0", "2,0,SOUTH,2,1", "2,1,WEST,1,1"})
    void moveForward_shouldUpdatePosition(int initialX, int initialY, Direction direction, int expectedX, int expectedY) {
        Plateau plateau = new Plateau(5, 5);
        Rover rover = new Rover(new Position(initialX, initialY), direction, new ArrayDeque<>());

        rover.moveForward(plateau);
        assertEquals(new Position(expectedX, expectedY), rover.getPosition());
    }


}

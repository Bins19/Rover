package com.rovers.domain;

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

}

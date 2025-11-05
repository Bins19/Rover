package com.rovers.domain;

import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RoverTest {

    @Test
    void turnLeft() {
        Rover rover = new Rover(new Position(0, 0), Direction.EAST, new ArrayDeque<>());

        rover.turnLeft();
        assertEquals(Direction.NORTH, rover.getDirection());

        rover.turnLeft();
        assertEquals(Direction.WEST, rover.getDirection());

        rover.turnLeft();
        assertEquals(Direction.SOUTH, rover.getDirection());

        rover.turnLeft();
        assertEquals(Direction.EAST, rover.getDirection());
    }

    @Test
    void turnRight() {
        Rover rover = new Rover(new Position(0, 0), Direction.SOUTH, new ArrayDeque<>());

        rover.turnRight();
        assertEquals(Direction.WEST, rover.getDirection());

        rover.turnRight();
        assertEquals(Direction.NORTH, rover.getDirection());

        rover.turnRight();
        assertEquals(Direction.EAST, rover.getDirection());

        rover.turnRight();
        assertEquals(Direction.SOUTH, rover.getDirection());
    }

}

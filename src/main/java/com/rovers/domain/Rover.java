package com.rovers.domain;

import java.util.Queue;

public class Rover {

    private Position position;
    private Direction direction;
    private Queue<Movement> movements;

    public Rover(Position position, Direction direction, Queue<Movement> movements) {
        this.position = position;
        this.direction = direction;
        this.movements = movements;
    }

    public Position getPosition() {
        return position;
    }

    public Direction getDirection() {
        return direction;
    }

    public Queue<Movement> getMovements() {
        return movements;
    }

    public void turnLeft() {
        this.direction = switch (direction) {
            case NORTH -> Direction.WEST;
            case SOUTH -> Direction.EAST;
            case EAST -> Direction.NORTH;
            case WEST -> Direction.SOUTH;
        };
    }

    public void turnRight() {
        this.direction = switch (direction) {
            case NORTH -> Direction.EAST;
            case SOUTH -> Direction.WEST;
            case EAST -> Direction.SOUTH;
            case WEST -> Direction.NORTH;
        };
    }

    public void moveForward(Plateau plateau) {
        Position nextPosition = switch (direction) {
            case NORTH -> new Position(position.x(), position.y() - 1);
            case SOUTH -> new Position(position.x(), position.y() + 1);
            case EAST -> new Position(position.x() + 1, position.y());
            case WEST -> new Position(position.x() - 1, position.y());
        };

        if (nextPosition.x() >= 0 && nextPosition.x() < plateau.width()
                && nextPosition.y() >= 0 && nextPosition.y() < plateau.height()) {
            this.position = nextPosition;
        }
    }

}

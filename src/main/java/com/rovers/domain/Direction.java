package com.rovers.domain;

public enum Direction {

    NORTH,
    SOUTH,
    EAST,
    WEST;

    public static Direction getDirection(String value) {
        return switch(value) {
            case "N" -> NORTH;
            case "S" -> SOUTH;
            case "E" -> EAST;
            case "W" -> WEST;
            default -> throw new IllegalArgumentException("Invalid direction: " + value);
        };
    }

}

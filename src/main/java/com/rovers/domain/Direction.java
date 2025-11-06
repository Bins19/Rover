package com.rovers.domain;

public enum Direction {

    NORTH("N"),
    SOUTH("S"),
    EAST("E"),
    WEST("W");

    private final String value;

    Direction(String value) {
        this.value = value;
    }

    public static Direction getDirection(String value) {
        return switch(value) {
            case "N" -> NORTH;
            case "S" -> SOUTH;
            case "E" -> EAST;
            case "W" -> WEST;
            default -> throw new IllegalArgumentException("Invalid direction: " + value);
        };
    }

    @Override
    public String toString() {
        return this.value;
    }

}

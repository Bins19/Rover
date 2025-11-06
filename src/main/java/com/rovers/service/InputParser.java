package com.rovers.service;

import com.rovers.domain.Direction;
import com.rovers.domain.Plateau;
import com.rovers.domain.Position;
import com.rovers.domain.Rover;

public class InputParser {

    public static final String PLATEAU_PARSING_ERROR_MESSAGE = "Invalid input. The input for a plateau should be: {maxX} {maxY}";

    public static final String ROVER_PARSING_ERROR_MESSAGE = "Invalid input. The input for a rover should be: {x} {y} {direction}";

    public Plateau parsePlateau(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException(PLATEAU_PARSING_ERROR_MESSAGE);
        }

        String[] parts = line.trim().split("\\s+");
        if (parts.length != 2) {
            throw new IllegalArgumentException(PLATEAU_PARSING_ERROR_MESSAGE);
        }

        try {
            int width = Integer.parseInt(parts[0]);
            int height = Integer.parseInt(parts[1]);
            return new Plateau(width, height);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(PLATEAU_PARSING_ERROR_MESSAGE, e);
        }
    }

    public Rover parseRover(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException(ROVER_PARSING_ERROR_MESSAGE);
        }

        String[] parts = line.trim().split("\\s+");
        if (parts.length != 3) {
            throw new IllegalArgumentException(ROVER_PARSING_ERROR_MESSAGE);
        }

        try {
            int x = Integer.parseInt(parts[0]);
            int y = Integer.parseInt(parts[1]);
            Direction direction = Direction.getDirection(parts[2]);
            return new Rover(new Position(x, y), direction);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(ROVER_PARSING_ERROR_MESSAGE, e);
        }
    }

}

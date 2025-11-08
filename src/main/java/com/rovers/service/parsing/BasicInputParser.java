package com.rovers.service.parsing;

import com.rovers.domain.Direction;
import com.rovers.domain.Plateau;
import com.rovers.domain.Position;
import com.rovers.domain.Rover;

public class BasicInputParser implements InputParser {

    public static final String PLATEAU_PARSING_ERROR_MESSAGE =
            "Line %d is invalid. The input for a plateau should be: {maxX} {maxY}";

    public static final String ROVER_PARSING_ERROR_MESSAGE =
            "Line %d is invalid. The input for a rover should be: {x} {y} {direction}";

    @Override
    public Plateau parsePlateau(String line, int lineNumber) {
        String errorMessage = String.format(PLATEAU_PARSING_ERROR_MESSAGE, lineNumber);
        String[] parts = this.verifyLine(line, 2, errorMessage);

        try {
            int width = Integer.parseInt(parts[0]);
            int height = Integer.parseInt(parts[1]);
            return new Plateau(width, height);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage, e);
        }
    }

    @Override
    public Rover parseRover(String line, int lineNumber) {
        String errorMessage = String.format(ROVER_PARSING_ERROR_MESSAGE, lineNumber);
        String[] parts = this.verifyLine(line, 3, errorMessage);

        try {
            int x = Integer.parseInt(parts[0]);
            int y = Integer.parseInt(parts[1]);
            Direction direction = Direction.getDirection(parts[2]);
            return new Rover(new Position(x, y), direction);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(errorMessage, e);
        }
    }

    private String[] verifyLine(String line, int expectedSize, String errorMessage) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException(errorMessage);
        }

        String[] parts = line.trim().split("\\s+");
        if (parts.length != expectedSize) {
            throw new IllegalArgumentException(errorMessage);
        }

        return parts;
    }

}

package com.rovers.service;

import com.rovers.domain.Direction;
import com.rovers.domain.Plateau;
import com.rovers.domain.Position;
import com.rovers.domain.Rover;

public class InputParser {

    public Plateau parsePlateau(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("Invalid input. The input for a plateau should be: {width} {height}");
        }

        String[] parts = line.trim().split("\\s+");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid input. The input for a plateau should be: {width} {height}");
        }

        try {
            int width = Integer.parseInt(parts[0]);
            int height = Integer.parseInt(parts[1]);
            return new Plateau(width, height);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid input. The input for a plateau should be: {width} {height}", e);
        }
    }

    public Rover parseRover(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("Invalid input. The input for a rover should be: {x} {y} {direction}");
        }

        String[] parts = line.trim().split("\\s+");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid input. The input for a rover should be: {x} {y} {direction}");
        }

        try {
            int x = Integer.parseInt(parts[0]);
            int y = Integer.parseInt(parts[1]);
            Direction direction = Direction.getDirection(parts[2]);
            return new Rover(new Position(x, y), direction);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid input. The input for a rover should be: {x} {y} {direction}", e);
        }
    }

}

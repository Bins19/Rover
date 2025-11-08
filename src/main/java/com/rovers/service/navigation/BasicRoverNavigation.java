package com.rovers.service.navigation;

import com.rovers.domain.Plateau;
import com.rovers.domain.Rover;

public class BasicRoverNavigation implements RoverNavigation {

    private static final char LEFT = 'L';
    private static final char RIGHT = 'R';
    private static final char FORWARD = 'M';

    @Override
    public void executeInstructions(Rover rover, String instructions, Plateau plateau) {
        for (char command : instructions.toCharArray()) {
            switch (command) {
                case LEFT -> rover.turnLeft();
                case RIGHT -> rover.turnRight();
                case FORWARD -> rover.moveForward(plateau);
                default -> throw new IllegalArgumentException("Invalid command: " + command);
            }
        }
    }

}

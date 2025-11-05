package com.rovers.service;

import com.rovers.domain.Plateau;
import com.rovers.domain.Rover;

public class RoverController {

    public void executeInstructions(Rover rover, String instructions, Plateau plateau) {
        for (char command : instructions.toCharArray()) {
            switch (command) {
                case 'L' -> rover.turnLeft();
                case 'R' -> rover.turnRight();
                case 'M' -> rover.moveForward(plateau);
                default -> throw new IllegalArgumentException("Invalid command: " + command);
            }
        }
    }

}

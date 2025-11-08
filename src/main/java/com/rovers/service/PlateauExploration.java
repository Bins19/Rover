package com.rovers.service;

import com.rovers.domain.Plateau;
import com.rovers.domain.Rover;
import com.rovers.service.navigation.RoverNavigation;
import com.rovers.service.parsing.InputParser;

import java.util.ArrayList;
import java.util.List;

public class PlateauExploration {

    public static final String NO_INPUT = "Empty input";

    public static final String INVALID_INPUT = "Invalid input format";

    private final InputParser inputParser;
    private final RoverNavigation roverNavigation;

    public PlateauExploration(InputParser inputParser, RoverNavigation roverNavigation) {
        this.inputParser = inputParser;
        this.roverNavigation = roverNavigation;
    }

    public List<Rover> explorePlateau(List<String> lines) {
        if(lines == null || lines.isEmpty()) {
            throw new IllegalArgumentException(NO_INPUT);
        }
        if(lines.size() < 3 && lines.size() % 2 == 0) {
            throw new IllegalArgumentException(INVALID_INPUT);
        }

        Plateau plateau = inputParser.parsePlateau(lines.getFirst(), 1);

        List<Rover> rovers = new ArrayList<>();
        for(int i=1; i<lines.size(); i+=2) {
            Rover rover = inputParser.parseRover(lines.get(i), i + 1);
            String instructions = lines.get(i + 1);
            roverNavigation.executeInstructions(rover, instructions, plateau);
            rovers.add(rover);
        }

        return rovers;
    }

}

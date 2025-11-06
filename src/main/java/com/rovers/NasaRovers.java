package com.rovers;

import com.rovers.domain.Plateau;
import com.rovers.domain.Rover;
import com.rovers.service.InputParser;
import com.rovers.service.OutputWriter;
import com.rovers.service.RoverController;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class NasaRovers {

    public static void main(String[] args) {
        if (args.length != 1) {
            throw new IllegalArgumentException("Usage: java -jar rover.jar <inputFile>");
        }

        Path inputFile = Path.of(args[0]);

        try {
            List<String> lines = Files.readAllLines(inputFile);

            InputParser inputParser = new InputParser();
            RoverController roverController = new RoverController();
            OutputWriter outputWriter = new OutputWriter();

            Plateau plateau = inputParser.parsePlateau(lines.get(0));

            List<Rover> rovers = new ArrayList<>();
            for(int i=1; i<lines.size(); i+=2) {
                Rover rover = inputParser.parseRover(lines.get(i));
                String instructions = lines.get(i + 1);
                roverController.executeInstructions(rover, instructions, plateau);
                rovers.add(rover);
            }

            List<String> outputLines = outputWriter.generateOutput(rovers);
            outputLines.forEach(System.out::println);
        } catch (IOException e) {
            System.err.println("Error reading input file");
        }
    }

}

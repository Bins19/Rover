package com.rovers;

import com.rovers.domain.Rover;
import com.rovers.service.InputParser;
import com.rovers.service.OutputWriter;
import com.rovers.service.PlateauExploration;
import com.rovers.service.RoverController;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class NasaRovers {

    public static void main(String[] args) {
        if (args.length != 1) {
            throw new IllegalArgumentException("Usage: java -jar rover.jar <inputFile>");
        }

        Path inputFile = Path.of(args[0]);

        try {
            InputParser inputParser = new InputParser();
            RoverController roverController = new RoverController();
            PlateauExploration plateauExploration = new PlateauExploration(inputParser, roverController);
            OutputWriter outputWriter = new OutputWriter();

            List<String> lines = Files.readAllLines(inputFile);

            List<Rover> rovers = plateauExploration.explorePlateau(lines);

            List<String> outputLines = outputWriter.generateOutput(rovers);
            outputLines.forEach(System.out::println);
        } catch (IOException e) {
            System.err.println("Error reading input file : " + e.getMessage());
        } catch(Exception e) {
            System.err.println("Error during exploration : " + e.getMessage());
        }
    }

}

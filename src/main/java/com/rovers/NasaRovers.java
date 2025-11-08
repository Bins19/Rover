package com.rovers;

import com.rovers.domain.Rover;
import com.rovers.service.parsing.BasicInputParser;
import com.rovers.service.navigation.RoverNavigation;
import com.rovers.service.parsing.InputParser;
import com.rovers.service.writer.ConsoleOutputWriter;
import com.rovers.service.PlateauExploration;
import com.rovers.service.navigation.BasicRoverNavigation;
import com.rovers.service.writer.OutputWriter;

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
            InputParser inputParser = new BasicInputParser();
            RoverNavigation roverNavigation = new BasicRoverNavigation();
            PlateauExploration plateauExploration = new PlateauExploration(inputParser, roverNavigation);
            OutputWriter outputWriter = new ConsoleOutputWriter();

            List<String> lines = Files.readAllLines(inputFile);

            List<Rover> rovers = plateauExploration.explorePlateau(lines);

            outputWriter.generateOutput(rovers);
        } catch (IOException e) {
            System.err.println("Error reading input file : " + e.getMessage());
        } catch(Exception e) {
            System.err.println("Error during exploration : " + e.getMessage());
        }
    }

}

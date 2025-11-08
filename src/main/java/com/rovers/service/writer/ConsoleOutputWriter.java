package com.rovers.service.writer;

import com.rovers.domain.Rover;

import java.util.List;

public class ConsoleOutputWriter implements OutputWriter {

    @Override
    public void generateOutput(List<Rover> rovers) {
        if(rovers == null || rovers.isEmpty()) {
            return;
        }
        rovers.stream()
                .map(rover ->
                    rover.getPosition().x() + " " +
                    rover.getPosition().y() + " " +
                    rover.getDirection())
                .forEach(System.out::println);
    }

}

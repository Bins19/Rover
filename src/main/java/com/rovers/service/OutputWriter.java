package com.rovers.service;

import com.rovers.domain.Rover;

import java.util.Collections;
import java.util.List;

public class OutputWriter {

    public List<String> generateOutput(List<Rover> rovers) {
        if(rovers == null || rovers.isEmpty()) {
            return Collections.emptyList();
        }
        return rovers.stream()
                .map(rover ->
                    rover.getPosition().x() + " " +
                    rover.getPosition().y() + " " +
                    rover.getDirection().name().charAt(0))
                .toList();
    }

}

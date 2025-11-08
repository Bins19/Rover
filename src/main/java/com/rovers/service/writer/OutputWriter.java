package com.rovers.service.writer;

import com.rovers.domain.Rover;

import java.util.List;

public interface OutputWriter {

    void generateOutput(List<Rover> rovers);

}

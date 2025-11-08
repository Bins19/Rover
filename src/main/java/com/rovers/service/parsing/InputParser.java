package com.rovers.service.parsing;

import com.rovers.domain.Plateau;
import com.rovers.domain.Rover;

public interface InputParser {

    Plateau parsePlateau(String line, int lineNumber);

    Rover parseRover(String line, int lineNumber);

}

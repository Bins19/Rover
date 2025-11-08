package com.rovers.service.navigation;

import com.rovers.domain.Plateau;
import com.rovers.domain.Rover;

public interface RoverNavigation {

    void executeInstructions(Rover rover, String instructions, Plateau plateau);

}

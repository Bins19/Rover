package service;

import com.rovers.domain.Direction;
import com.rovers.domain.Plateau;
import com.rovers.domain.Position;
import com.rovers.domain.Rover;
import com.rovers.service.RoverController;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoverControllerTest {

    @Test
    void executeInstructions_shouldThrowException_whenInvalidInstruction() {
        Plateau plateau = new Plateau(5, 5);
        Rover rover = new Rover(new Position(1, 1), Direction.NORTH);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new RoverController().executeInstructions(rover, "D", plateau));

        assertEquals("Invalid command: D", exception.getMessage());
    }

    @Test
    void executeInstructions_shouldMoveForward() {
        Plateau plateau = new Plateau(5, 5);
        Rover rover = new Rover(new Position(1, 1), Direction.NORTH);

        new RoverController().executeInstructions(rover, "M", plateau);

        assertEquals(new Position(1, 0), rover.getPosition());
    }

    @Test
    void executeInstructions_shouldRotate() {
        Plateau plateau = new Plateau(5, 5);
        Rover rover = new Rover(new Position(1, 1), Direction.NORTH);

        new RoverController().executeInstructions(rover, "L", plateau);

        assertEquals(new Position(1, 1), rover.getPosition());
        assertEquals(Direction.WEST, rover.getDirection());
    }

    @Test
    void executeInstructions_shouldExecuteSequence() {
        Plateau plateau = new Plateau(5, 5);
        Rover rover = new Rover(new Position(1, 1), Direction.NORTH);

        new RoverController().executeInstructions(rover, "LMLM", plateau);

        assertEquals(new Position(0, 2), rover.getPosition());
        assertEquals(Direction.SOUTH, rover.getDirection());
    }

}

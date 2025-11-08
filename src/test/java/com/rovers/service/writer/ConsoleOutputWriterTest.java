package com.rovers.service.writer;

import com.rovers.domain.Direction;
import com.rovers.domain.Position;
import com.rovers.domain.Rover;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ConsoleOutputWriterTest {

    private ConsoleOutputWriter consoleOutputWriter;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream printStream = System.out;

    @BeforeEach
    void setUp() {
        consoleOutputWriter = new ConsoleOutputWriter();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(printStream);
    }

    @Test
    void generateOutput_shouldPrintNothing_whenInputNull() {
        consoleOutputWriter.generateOutput(null);

        assertEquals("", outputStream.toString());
    }

    @Test
    void generateOutput_shouldPrintNothing_whenInputEmpty() {
        consoleOutputWriter.generateOutput(Collections.emptyList());

        assertEquals("", outputStream.toString());
    }

    @Test
    void generateOutput_shouldPrintOneLine() {
        Rover rover = new Rover(new Position(1, 1), Direction.NORTH);

        consoleOutputWriter.generateOutput(List.of(rover));

        assertEquals("""
            1 1 N
            """, outputStream.toString());
    }

    @Test
    void generateOutput_shouldPrintMultiplesLines() {
        Rover rover1 = new Rover(new Position(1, 1), Direction.NORTH);
        Rover rover2 = new Rover(new Position(1, 3), Direction.SOUTH);
        Rover rover3 = new Rover(new Position(2, 4), Direction.WEST);

        consoleOutputWriter.generateOutput(List.of(rover1, rover2, rover3));

        assertEquals("""
            1 1 N
            1 3 S
            2 4 W
            """, outputStream.toString());
    }

}

package com.rovers.service;

import com.rovers.domain.Direction;
import com.rovers.domain.Position;
import com.rovers.domain.Rover;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OutputWriterTest {

    @Test
    void generateOutput_shouldReturnEmptyList_whenInputNull() {
        List<String> lines = new OutputWriter().generateOutput(null);

        assertNotNull(lines);
        assertEquals(0, lines.size());
    }

    @Test
    void generateOutput_shouldReturnEmptyList_whenInputEmpty() {
        List<String> lines = new OutputWriter().generateOutput(Collections.emptyList());

        assertNotNull(lines);
        assertEquals(0, lines.size());
    }

    @Test
    void generateOutput_shouldReturnOneLine() {
        Rover rover = new Rover(new Position(1, 1), Direction.NORTH);

        List<String> lines = new OutputWriter().generateOutput(List.of(rover));

        assertNotNull(lines);
        assertEquals(1, lines.size());
        assertEquals("1 1 N", lines.get(0));
    }

    @Test
    void generateOutput_shouldReturnMultiplesLines() {
        Rover rover1 = new Rover(new Position(1, 1), Direction.NORTH);
        Rover rover2 = new Rover(new Position(1, 3), Direction.SOUTH);
        Rover rover3 = new Rover(new Position(2, 4), Direction.WEST);

        List<String> lines = new OutputWriter().generateOutput(List.of(rover1, rover2, rover3));

        assertNotNull(lines);
        assertEquals(3, lines.size());
        assertEquals("1 1 N", lines.get(0));
        assertEquals("1 3 S", lines.get(1));
        assertEquals("2 4 W", lines.get(2));
    }

}
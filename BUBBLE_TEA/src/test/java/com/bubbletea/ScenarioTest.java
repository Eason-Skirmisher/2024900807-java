package com.bubbletea;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.*;
import java.nio.file.*;
import java.util.List;

class ScenarioTest {
    @Test
    void publicScenario() throws IOException {
        InputStream realIn = System.in;
        PrintStream realOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        try {
            System.setIn(new FileInputStream("scenario.txt"));
            System.setOut(new PrintStream(captured, true, "UTF-8"));
            Main.main(new String[0]);
        } finally {
            System.setIn(realIn);
            System.setOut(realOut);
        }
        List<String> expected = Files.readAllLines(Path.of("expected.txt"));
        List<String> actual = captured.toString("UTF-8").lines().toList();
        for (int i = 0; i < Math.min(expected.size(), actual.size()); i++) {
            assertEquals(expected.get(i), actual.get(i), "Line " + (i + 1) + " of expected.txt");
        }
        assertEquals(expected.size(), actual.size(), "Number of lines");
    }
}

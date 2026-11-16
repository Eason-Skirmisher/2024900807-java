package com.bubbletea.ui;

import java.util.List;
import java.util.Scanner;

/**
 * GIVEN FILE. Do not change it.
 *
 * It reads the commands, one line at a time, and cuts each line into words.
 * It uses Scanner and split: we did not study them, so the comments explain each line.
 *
 * How to use it in your console:
 *
 *     CommandReader reader = new CommandReader();
 *     String[] words = reader.nextCommand();
 *     while (words != null) {
 *         // words[0] is the command, words[1] is the first value, ...
 *         words = reader.nextCommand();
 *     }
 */
public class CommandReader {

    // A Scanner reads text. System.in is what the user types (or a file, in ScenarioTest).
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Returns the words of the next command.
     * Example: the line "ADD_CUP 1 D02 L LESS PEARL,PUDDING"
     * gives ["ADD_CUP", "1", "D02", "L", "LESS", "PEARL,PUDDING"].
     *
     * It skips the empty lines and the lines that start with #.
     * It returns null when there is no line left: the input is finished.
     */
    public String[] nextCommand() {
        // hasNextLine() is true while there is one more line to read.
        while (scanner.hasNextLine()) {
            // nextLine() gives the line. trim() removes the spaces at both ends.
            String line = scanner.nextLine().trim();
            if (!line.isEmpty() && !line.startsWith("#")) {
                // split cuts the text at each space. "\\s+" means: one space or more.
                return line.split("\\s+");
            }
        }
        return null;
    }

    /**
     * Cuts the last word of ADD_CUP into topping names.
     * "PEARL,PUDDING" gives [PEARL, PUDDING]. "-" gives an empty list.
     * The names are Strings: you still have to check them.
     */
    public List<String> toppingNames(String word) {
        if (word.equals("-")) {
            return List.of();
        }
        // split cuts the text at each comma.
        return List.of(word.split(","));
    }

    /**
     * Turns fen into text with two decimals: 1260 gives "12.60".
     * Use it only to print: in your model and your service, money stays an int.
     */
    public String money(int fen) {
        return String.format("%d.%02d", fen / 100, fen % 100);
    }
}

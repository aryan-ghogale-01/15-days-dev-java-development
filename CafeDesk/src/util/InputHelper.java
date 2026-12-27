package util;

import java.util.NoSuchElementException;
import java.util.Scanner;

/** Reads whole lines so numeric input never leaves a newline behind. */
public class InputHelper {
    private final Scanner scanner;

    public InputHelper(Scanner scanner) {
        this.scanner = scanner;
    }

    public String text(String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            if (!scanner.hasNextLine()) throw new NoSuchElementException();
            String value = scanner.nextLine().strip();
            if (!value.isBlank() && !value.matches(".*[\\p{Cntrl}].*")) return value;
            System.out.println("Enter nonblank text without control characters.");
        }
    }

    public int number(String prompt, int min, int max) {
        while (true) {
            try {
                int value = Integer.parseInt(text(prompt));
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException invalid) {
                // Both malformed and out-of-range entries get a range hint.
            }
            System.out.println("Enter a whole number from " + min + " to " + max + ".");
        }
    }
}

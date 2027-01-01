package utils;

import java.util.Locale;
import java.util.Scanner;

/** Line-oriented prompts shared by the menu and its actions. */
public class Input {
  private final Scanner scanner = new Scanner(System.in);

  public String read(String prompt) {
    System.out.print(prompt + ": ");
    String s = scanner.nextLine().strip();
    if (s.matches(".*\\p{Cntrl}.*"))
      throw new IllegalArgumentException("Control characters are not supported.");
    return s;
  }

  public String text(String label) {
    String s = read(label);
    if (s.isBlank()) throw new IllegalArgumentException(label + " is required.");
    return s;
  }

  public String id(String label) {
    return text(label).toUpperCase(Locale.ROOT);
  }

  public int number(String label, int min, int max) {
    while (true) {
      try {
        int n = Integer.parseInt(read(label));
        if (n >= min && n <= max) return n;
      } catch (IllegalArgumentException invalid) {
        /* Show range below. */
      }
      System.out.printf("Enter an integer from %d to %d.%n", min, max);
    }
  }

  public boolean confirm(String action) {
    return read(action + " [y/N]").equalsIgnoreCase("y");
  }
}

import java.util.Locale;
import ui.ConsoleUI;

public class Main {
  public static void main(String[] args) {
    Locale.setDefault(Locale.ROOT);
    try {
      try (var session = utils.Store.lock()) {
        if (session.isValid()) new ConsoleUI().run();
      }
    } catch (java.util.NoSuchElementException end) {
      System.out.println("Input closed.");
    } catch (Exception error) {
      System.out.println("Cannot start: " + error.getMessage());
    }
  }
}

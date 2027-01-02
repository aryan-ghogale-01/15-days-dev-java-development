package ui;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Properties;
import services.Analysis;
import utils.Input;
import utils.Times;

/** Render the console, prompt for values and dispatch validated menu choices. */
public class ConsoleUI {
  private final Input in = new Input();
  private Analysis data;

  public void run() {
    System.out.println("LogLens | Inspect service health and error bursts");
    while (true) {
      System.out.println(
          "\n"
              + "-- LogLens --\n"
              + "1. Load Log File\n"
              + "2. View Analysis Summary\n"
              + "3. Filter Log Entries\n"
              + "4. View Frequent Errors\n"
              + "5. Detect Incidents\n"
              + "6. Export CSV Report\n"
              + "7. Exit");
      int choice = in.number("Choice", 1, 7);
      if (choice == 7) {
        System.out.println("Goodbye.");
        return;
      }
      try {
        action(choice);
      } catch (NoSuchElementException eof) {
        throw eof;
      } catch (Exception problem) {
        System.out.println("Action declined: " + problem.getMessage());
      }
    }
  }

  private void action(int choice) throws Exception {
    switch (choice) {
      case 1 -> {
        String path = in.read("Log path (Enter for data/mixed-errors.log)");
        var rules = new Properties();
        try (var r = Files.newBufferedReader(Path.of("data/rules.txt"))) {
          rules.load(r);
        }
        data =
            new Analysis(
                Path.of(path.isEmpty() ? "data/mixed-errors.log" : path),
                Integer.parseInt(rules.getProperty("threshold")),
                Integer.parseInt(rules.getProperty("minutes")));
        data.summary();
      }
      case 2 -> active().summary();
      case 3 -> {
        active();
        System.out.println("Leave any filter blank. Dates: YYYY-MM-DD HH:mm:ss");
        var hits =
            data.filter(
                in.read("Level").toUpperCase(Locale.ROOT),
                in.read("Keyword"),
                time("Start", LocalDateTime.MIN),
                time("End", LocalDateTime.MAX));
        System.out.println("Matches: " + hits.size());
        for (var e : hits)
          System.out.printf("%s %-6s %s%n", Times.FORMAT.format(e.time()), e.level(), e.message());
      }
      case 4 -> {
        var list = active().frequent();
        if (list.isEmpty()) System.out.println("No errors.");
        for (var e : list) System.out.printf("%6d  %s%n", e.getValue(), e.getKey());
      }
      case 5 -> {
        var list = active().incidents();
        if (list.isEmpty()) System.out.println("No incidents.");
        for (var e : list)
          System.out.printf("%s to %s | %d errors | %s%n", e.start(), e.end(), e.count(), e.top());
      }
      case 6 -> {
        active();
        Path p = Path.of("output/report.csv");
        if (Files.exists(p) && !in.confirm("Overwrite report")) return;
        data.export(p);
        System.out.println("Saved " + p);
      }
    }
  }

  private Analysis active() {
    if (data == null) throw new IllegalArgumentException("Load a file first.");
    return data;
  }

  private LocalDateTime time(String label, LocalDateTime fallback) {
    String s = in.read(label);
    return s.isEmpty() ? fallback : Times.parse(s);
  }
}

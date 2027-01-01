package ui;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.NoSuchElementException;
import models.Hit;
import services.Index;
import utils.Input;

/** Render the console, prompt for values and dispatch validated menu choices. */
public class ConsoleUI {
  private final Input in = new Input();
  private Path folder = Path.of("data/documents");
  private final Path file = Path.of("output/index.tsv");
  private Index index;
  private List<Hit> hits = List.of();

  public void run() {
    System.out.println("DocSeek | Search your local notes by word frequency");
    while (true) {
      System.out.println(
          "\n"
              + "-- DocSeek --\n"
              + "1. Scan Document Directory\n"
              + "2. Build Search Index\n"
              + "3. Search Documents\n"
              + "4. Preview Document\n"
              + "5. View Index Statistics\n"
              + "6. Load Saved Index\n"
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
        String raw = in.read("Directory (Enter for sample)");
        Path path = Path.of(raw.isBlank() ? "data/documents" : raw);
        var scan = Index.scan(path);
        folder = path;
        index = null;
        hits = List.of();
        System.out.println("Candidates: " + scan.count() + ". Build with option 2.");
      }
      case 2 -> {
        if (Files.exists(file) && !in.confirm("Replace saved index")) return;
        var fresh = Index.build(folder);
        fresh.save(file);
        index = fresh;
        hits = List.of();
        System.out.println("Saved documents: " + index.count());
      }
      case 3 -> {
        String q = in.text("Search words");
        hits = active().search(q);
        if (hits.isEmpty()) System.out.println("No matching documents.");
        int n = 1;
        for (var h : hits) {
          System.out.printf(
              "%3d  %s | terms %d | score %d%n%s%n%s%n",
              n++,
              Path.of(h.path()).getFileName(),
              h.matched(),
              h.score(),
              h.path(),
              index.snippet(h.path(), q));
        }
      }
      case 4 -> {
        if (hits.isEmpty()) {
          System.out.println("Search before preview.");
          return;
        }
        var h = hits.get(in.number("Result", 1, hits.size()) - 1);
        String s = index.read(h.path());
        System.out.println(s.substring(0, Math.min(600, s.length())));
      }
      case 5 -> active().stats();
      case 6 -> {
        index = Index.load(file);
        folder = index.directory();
        hits = List.of();
        System.out.println("Loaded documents: " + index.count());
      }
    }
  }

  private Index active() {
    if (index == null) throw new IllegalArgumentException("Build or load an index first.");
    return index;
  }
}

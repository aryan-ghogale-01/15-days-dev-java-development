import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Comparator;
import models.Stage;
import services.Dispatch;

public class Checks {
  static int passed;

  static void check(boolean value, String title) {
    if (!value) throw new AssertionError(title);
    System.out.println("PASS " + title);
    passed++;
  }

  interface Attempt {
    void run() throws Exception;
  }

  static void rejects(Attempt a, String title) throws Exception {
    try {
      a.run();
    } catch (IllegalArgumentException | IOException expected) {
      check(true, title);
      return;
    }
    throw new AssertionError(title);
  }

  public static void main(String[] args) throws Exception {
    Path tmp = Files.createTempDirectory("checks");
    try {
      var path = tmp.resolve("p.csv");
      var a = new Dispatch(path);
      var p = a.book("Ira", "0000000000", "Ram", "0000000001", "A", "B", "2", "100", "STANDARD");
      check(p.id().equals("PT10016"), "new ID");
      check(p.fee().toString().equals("140.00"), "standard");
      check(a.price("2", "100", "EXPRESS").toString().equals("182.00"), "express");
      rejects(() -> a.price("-1", "1", "EXPRESS"), "negative weight");
      rejects(() -> a.move(p.id(), Stage.DELIVERED, "B", ""), "skip");
      check(a.move(p.id(), Stage.DISPATCHED, "A", "").history().size() == 2, "valid handoff");
      var b = new Dispatch(path);
      check(b.find(p.id()).history().size() == 2, "history restored");
      check(
          b.book("Ira", "0000000000", "Ram", "0000000001", "A", "B", "2", "100", "STANDARD")
              .id()
              .equals("PT10017"),
          "restart ID");
      check(
          Stage.DELIVERY_FAILED.allows(Stage.OUT_FOR_DELIVERY)
              && !Stage.DELIVERED.allows(Stage.DISPATCHED),
          "retry and final state");
      Files.writeString(
          path, Files.readAllLines(path).getFirst() + "\n", StandardOpenOption.APPEND);
      rejects(() -> new Dispatch(path), "duplicate rejected");
      System.out.println("Passed " + passed);
    } finally {
      try (var paths = Files.walk(tmp)) {
        for (Path p : paths.sorted(Comparator.reverseOrder()).toList()) Files.delete(p);
      }
    }
  }
}

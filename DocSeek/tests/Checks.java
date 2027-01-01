import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import services.Index;
import utils.Text;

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
      Path a = Files.createDirectories(tmp.resolve("a")),
          b = Files.createDirectories(tmp.resolve("b"));
      check(Index.scan(a).count() == 0, "empty folder");
      Files.writeString(a.resolve("x.txt"), "Java! java queue");
      Files.writeString(b.resolve("x.txt"), "Queue graph");
      Files.writeString(tmp.resolve("c.md"), "graph");
      Files.writeString(tmp.resolve("d.bin"), "ignored");
      var x = Index.build(tmp);
      check(x.count() == 3, "recursive selection");
      check(Text.tokens("A,b!42").equals(List.of("b", "42")), "punctuation");
      check(Text.tokens("the AND").isEmpty(), "stop words");
      String id = Path.of("a", "x.txt").toString();
      check(x.frequency("java", id) == 2, "posting");
      check(x.search("JAVA").size() == 1, "case");
      var h = x.search("java queue graph Java");
      check(h.size() == 3, "OR");
      check(h.getFirst().score() == 3 && h.getFirst().path().equals(id), "ranking");
      var file = tmp.resolve("test.tsv");
      x.save(file);
      check(Index.load(file).search("java queue graph").equals(h), "index reload");
      Files.delete(a.resolve("x.txt"));
      rejects(() -> x.read(id), "missing preview");
      System.out.println("Passed " + passed);
    } finally {
      try (var paths = Files.walk(tmp)) {
        for (Path p : paths.sorted(Comparator.reverseOrder()).toList()) Files.delete(p);
      }
    }
  }
}

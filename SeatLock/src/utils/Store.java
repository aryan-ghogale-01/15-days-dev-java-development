package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

/** Keep the original samples separate and publish complete journals by atomic replacement. */
public class Store {
  public static java.nio.channels.FileLock lock() throws IOException {
    Files.createDirectories(Path.of("output"));
    var channel =
        java.nio.channels.FileChannel.open(
            Path.of("output/session.lock"), StandardOpenOption.CREATE, StandardOpenOption.WRITE);
    var lock = channel.tryLock();
    if (lock == null) {
      channel.close();
      throw new IOException("Already running in this folder.");
    }
    return lock;
  }

  private final Path file;
  private final List<String> rows;

  public Store(Path path, Path sample) throws IOException {
    file = path;
    rows = Files.readAllLines(Files.notExists(file) ? sample : file);
    if (rows.isEmpty()) throw new IOException("Empty journal. Restore a valid copy.");
  }

  public List<String> entries() {
    return List.copyOf(rows);
  }

  public void append(String... fields) throws IOException {
    for (String field : fields)
      if (field.isBlank() || field.matches(".*[,\\r\\n].*"))
        throw new IllegalArgumentException("Fields must be nonempty and comma-free.");
    var copy = new ArrayList<>(rows);
    String line = String.join(",", fields);
    copy.add(line);
    Files.createDirectories(file.getParent());
    Path temp = Files.createTempFile(file.getParent(), "save", ".tmp");
    try {
      Files.write(temp, copy);
      Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
      rows.add(line);
    } finally {
      Files.deleteIfExists(temp);
    }
  }
}

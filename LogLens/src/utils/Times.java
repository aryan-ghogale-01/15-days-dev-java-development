package utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

/** Strict local timestamp conversion. */
public class Times {
  public static final DateTimeFormatter FORMAT =
      DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss").withResolverStyle(ResolverStyle.STRICT);

  public static LocalDateTime parse(String text) {
    return LocalDateTime.parse(text, FORMAT);
  }
}

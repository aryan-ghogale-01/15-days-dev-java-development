package models;

import java.time.LocalDateTime;

/** One validated local timestamp, severity and message. */
public record Entry(LocalDateTime time, Level level, String message) {
  public enum Level {
    INFO,
    DEBUG,
    WARN,
    ERROR
  }
}

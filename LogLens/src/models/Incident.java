package models;

import java.time.LocalDateTime;

/** Union of overlapping qualifying windows of errors. */
public record Incident(LocalDateTime start, LocalDateTime end, int count, String top) {}

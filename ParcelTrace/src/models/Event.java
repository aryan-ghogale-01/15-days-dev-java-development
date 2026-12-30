package models;

import java.time.LocalDateTime;

/** A location and status recorded at a local time. */
public record Event(LocalDateTime time, Stage status, String location, String note) {}

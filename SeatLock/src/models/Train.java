package models;

import java.time.LocalDate;
import java.time.LocalTime;

/** Fictional route with a fixed departure date and capacity. */
public record Train(
    String id,
    String name,
    String from,
    String to,
    LocalDate date,
    LocalTime departure,
    LocalTime arrival,
    int capacity) {}

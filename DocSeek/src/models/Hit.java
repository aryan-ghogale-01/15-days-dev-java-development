package models;

/** A ranked relative document reference with distinct match count. */
public record Hit(String path, int matched, int score) {}

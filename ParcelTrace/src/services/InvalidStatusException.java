package services;

/** A rejected handoff leaves the previous shipment intact. */
public class InvalidStatusException extends IllegalArgumentException {
  private static final long serialVersionUID = 1L;

  public InvalidStatusException(String message) {
    super(message);
  }
}

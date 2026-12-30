package models;

/** Seat zero denotes an unassigned request. */
public record Ticket(
    String pnr, String train, String name, int age, String phone, int seat, Status status) {
  public enum Status {
    CONFIRMED,
    WAITLISTED,
    CANCELLED
  }

  public Ticket change(int number, Status state) {
    return new Ticket(pnr, train, name, age, phone, number, state);
  }
}

package models;

/** Legal courier handoffs, including a retry after failed delivery. */
public enum Stage {
  BOOKED,
  DISPATCHED,
  IN_TRANSIT,
  OUT_FOR_DELIVERY,
  DELIVERED,
  DELIVERY_FAILED;

  public boolean allows(Stage next) {
    return switch (this) {
      case BOOKED -> next == DISPATCHED;
      case DISPATCHED -> next == IN_TRANSIT;
      case IN_TRANSIT, DELIVERY_FAILED -> next == OUT_FOR_DELIVERY;
      case OUT_FOR_DELIVERY -> next == DELIVERED || next == DELIVERY_FAILED;
      case DELIVERED -> false;
    };
  }
}

package services;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import models.Ticket;
import models.Train;

/** Five workers meet at a barrier before booking on a private one-seat train. */
public class Race {
  public static List<Ticket> run() throws Exception {
    Train demo =
        new Train("D", "Demo", "A", "B", LocalDate.now(), LocalTime.NOON, LocalTime.MAX, 1);
    Bookings privateDesk = new Bookings(demo);
    var gate = new CyclicBarrier(5);
    var tasks = new ArrayList<Future<Ticket>>();
    try (var executor = Executors.newFixedThreadPool(5)) {
      for (int i = 1; i <= 5; i++) {
        String name = "Rider " + i;
        tasks.add(
            executor.submit(
                () -> {
                  gate.await(10, TimeUnit.SECONDS);
                  return privateDesk.book("D", name, 25, "0000000000", demo.date().toString());
                }));
      }
      var result = new ArrayList<Ticket>();
      for (var task : tasks) result.add(task.get());
      return result;
    }
  }
}

package utils;

import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/** Split Unicode letter and number runs and discard common function words. */
public class Text {
  public static final Pattern WORD = Pattern.compile("[\\p{L}\\p{N}]+");
  public static final Set<String> STOP =
      Set.of(
          "a", "an", "and", "the", "to", "of", "in", "on", "for", "with", "as", "is", "at", "by",
          "or", "it", "from", "are", "this", "that", "be", "was", "can", "when", "has", "its",
          "into", "each");

  public static List<String> tokens(String s) {
    return WORD.matcher(s)
        .results()
        .map(m -> m.group().toLowerCase(Locale.ROOT))
        .filter(w -> !STOP.contains(w))
        .toList();
  }
}

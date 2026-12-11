import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Exercise (Chapter 7: Collections) — making a class {@code Iterable}.
 *
 * A class that implements {@code Iterable<E>} can be used in an enhanced
 * for-loop ("for-each"). {@code Week} already declares
 * {@code implements Iterable<String>}, but its {@link #iterator()} method is not
 * finished. Complete it so it yields the seven days in order (Sunday first).
 * Edit only this file.
 *
 * How iteration works: {@code for (String day : week)} calls {@code week.iterator()}
 * once to get an {@code Iterator<String>}, then repeatedly calls {@code hasNext()}
 * and {@code next()} on it.
 *
 * Relevant reading: Chapter 7. Collections.
 */

// GOAL HERE: we are building the bts machinery that lets Java's enhanced for loop work on a custom Week type.
// the for-loop call happens in 'main'!

public class Week implements Iterable<String> {

  private final String[] days = {
    "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"
  };

  /**
   * Returns the day at the given index (0 = Sunday ... 6 = Saturday).
   *
   * @param i the index
   * @return the day name at that index
   */
  public String getDay(int i) {
    return days[i];
  }

  // to implement interface Iterable<String>, we must implement iterator() which outputs type Iterator<String>...
  @Override
  public Iterator<String> iterator() {
    // TODO: return an Iterator<String> that yields days[0], days[1], ... in
    //       order. The usual approach is a small (nested) class that implements
    //       Iterator<String>:
    //         - hasNext() reports whether any days remain;
    //         - next() returns the next day and advances, or throws
    //           java.util.NoSuchElementException if none remain.
    //       Replace the empty iterator below with an instance of your class.
    return new DayIterator(); // Line W1
  }

  // to implement method iterator(), we must implement its output type Iterator<String> via a nested class...
  private class DayIterator implements Iterator<String> {
    private int currentIndex = 0; // Line D1

    @Override
    public boolean hasNext() {
      return currentIndex < days.length; // Line D2
    }

    @Override
    public String next() {
      if (!hasNext()) {
        throw new NoSuchElementException(); // Line D3
      }
      String day = days[currentIndex];
      currentIndex++;
      return day; // Line D4: reads currentIndex, returns day, adds +1
    }
  }

  /** Prints each day of the week, one per line. */
  public static void main(String[] args) {
    Week week = new Week(); // Line M1
    for (String day : week) { // Line M2 (Outer loop)
      // for (String innerDay : week) { // Line M3 (Inner loop)
      System.out.println(day); // Line M4
    }
  }
}

// HOW IT WORKS: At runtime, the generated loop simply reads the boolean returned at hasNext() to decide whether to call next() again
// or to exit -> this is compiler logic that goes on in the background specifically because it knows the target expression in the
// for loop has a type implementing Iterable.

// NOTE: Yes—that is the core reason for a separate DayIterator class. Each time a loop starts on week, iterator()
// returns a brand-new DayIterator object with its own currentIndex field, so concurrent or nested loops never overwrite
// each other's position.
//
// One DayIterator instance is created for the outer loop, and one DayIterator instance is created each time the inner
// loop runs (7 times for the 7 days), making 8 DayIterator objects in total.

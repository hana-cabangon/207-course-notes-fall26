/**
 * Exercise (Chapter 5: Java Gotchas and Subtleties) — shadowing, array copying,
 * and autoboxing.
 *
 * Each method below has a subtle bug of the kind described in this chapter. Fix
 * all three so the tests pass. Edit only this file.
 *
 * Relevant reading: 5.1 Shadowing, 5.2 Array Copy, 5.3 Autoboxing.
 */
public class Gotchas {

  private String name = "";

  /**
   * Returns this object's name.
   *
   * @return the current name
   */
  public String getName() {
    return name;
  }

  /**
   * Sets this object's name (Chapter 5.1: shadowing). The parameter {@code name}
   * shadows the field {@code name}, so writing {@code name = name} just assigns
   * the parameter to itself and leaves the field unchanged.
   *
   * @param name the new name
   */
  public void setName(String name) {
    // TODO: assign the parameter to the FIELD (hint: use `this`).
    // SOLUTION:
    this.name = name; // this.name = field variable VS. name = parameter passed
  }

  /**
   * Returns an independent deep copy of a 2-D array (Chapter 5.2: array copy).
   * {@code grid.clone()} copies only the outer array — the inner arrays are
   * shared with the original, so modifying the copy would modify the original.
   *
   * @param grid a 2-D array
   * @return a copy whose inner arrays are also copies (nothing shared with grid)
   */
  public static int[][] deepCopy(int[][] grid) {
    // TODO: build a new outer array and copy EACH inner array too, so that
    //       nothing is shared with `grid`.

    // SOLUTION: No null grid check
//    int[][] outerCopy = grid.clone(); // outer array is independent, but inner arrays are still shared
//    for (int i = 0; i < outerCopy.length; i++) {
//      outerCopy[i] = grid[i].clone();
//      }
//    return outerCopy;

    // ALTERNATE SOLUTION: To check for null grids passed
    if (grid == null) {
      return null;
    }
    int[][] outerCopy = grid.clone(); // creates outer array copy
    for (int i = 0; i < outerCopy.length; i++) {
      if (outerCopy[i] == null) {
        outerCopy[i] = null;
      }
      outerCopy[i] = grid[i].clone(); // creates inner array copy
    }
    return outerCopy;
  }
  // IF we were tasked to create copies of the objects within the inner arrays then we'd need 2 for-loops!

  /**
   * Returns whether two Integers represent the same int value (Chapter 5.3:
   * autoboxing). Using {@code ==} compares object references, which is only
   * reliable for small cached values — for larger values, two equal Integers
   * can be different objects.
   *
   * @param a the first value
   * @param b the second value
   * @return true iff a and b hold the same int value
   */
  public static boolean sameValue(Integer a, Integer b) {
    // TODO: compare the VALUES, not the references.
    // SOLUTION:
    return java.util.Objects.equals(a, b); // safest option to avoid NullPointerException

    // return a.equals(b);
    //  -> TRAP! If one or both of the values is null, it throws NullPointerException

    // UNBOXING explicitly (using the Integer method .intValue() to convert back to primitive)
    // return a.intValue() == b.intValue();
    //  -> could still result in NullPointerException

    // UNBOXING implicitly (compiler automatically inserts .intValue() BTS, so this implementation still runs)
    // int aa = a;
    // int bb = b;
    // return aa == bb;
    //  -> could still result in NullPointerException
  }
}

// NOTE! No 'main' method hence there is nothing to run here, test implementation by running the test file.
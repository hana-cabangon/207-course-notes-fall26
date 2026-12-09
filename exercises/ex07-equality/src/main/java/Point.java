import java.util.Objects;

/**
 * Exercise (Chapter 2: Classes) — overriding {@code toString}, {@code equals},
 * and {@code hashCode}.
 *
 * Every class inherits these methods from {@code Object}, but the defaults
 * compare by identity (are these the *same* object?) rather than by value.
 * Override the three methods below so two points with the same coordinates are
 * treated as equal. Edit only this file.
 *
 * Remember the contract: if {@code a.equals(b)} is true, then
 * {@code a.hashCode() == b.hashCode()} must also be true.
 *
 * Relevant reading: 2.6.1. toString, 2.6.2. equals, 2.6.3. hashCode.
 */
public class Point {

  private final int x;
  private final int y;

  /**
   * Creates a point.
   *
   * @param x the x-coordinate
   * @param y the y-coordinate
   */
  // CONSTRUCTOR -> as no return type!
  // NOTE! It does not mean its saving the object as (x,y) -> it's saving an object in memory with 2 fields, that's it.
  public Point(int x, int y) {
    this.x = x;
    this.y = y;
  }

  // METHOD
  public int getX() {
    return x;
  }

  // METHOD
  public int getY() {
    return y;
  }

  /**
   * Returns this point formatted as {@code "(x, y)"} — for example
   * {@code "(3, 4)"}.
   *
   * @return the string form of this point
   */
  @Override
  public String toString() {
    // TODO
    // SOLUTION:
    return "(" + String.valueOf(x) + ", " + String.valueOf(y) + ")";
  }

  /**
   * Returns whether {@code o} is a Point with the same x and y as this one.
   *
   * @param o the object to compare with
   * @return true iff o is a Point with equal coordinates
   */
  @Override
  public boolean equals(Object o) {
    // TODO: check that o is a Point (use `instanceof`), cast it, and compare
    //       the x and y fields.

    // SOLUTION:

    // 1. Check if they're the same object
    if (this == o) {
      return true;
    }

    // 2. Check if it's not even a Point
    if (!(o instanceof Point)) {
      return false;
    }

    // 3. If it's a Point, we have to cast down its Object label to Point because type Object doesn't have x/y fields
    Point newPoint = (Point) o; // casting DOWN
    return this.x == newPoint.x && this.y == newPoint.y;
    }
//  INCORRECT: return this.x == o.x && this.y == o.y
//  Because even though every Point is an Object, not every Object is a point; no x/y fields.

  /**
   * Returns a hash code consistent with {@link #equals(Object)} — equal points
   * must return the same value.
   *
   * @return a hash code derived from x and y
   */
  @Override
  public int hashCode() {
    // TODO: Objects.hash(x, y) is an easy way to combine the fields.
    // SOLUTION:
    return Objects.hash(x, y); // Objects is a subclass of Object that contains static method .hash()
    // Check Java API doc -> hash just takes a sequence of input values
  }
}

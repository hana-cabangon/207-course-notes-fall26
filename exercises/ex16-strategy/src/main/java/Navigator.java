/**
 * Exercise (Chapter 12: Design Patterns) — the Strategy pattern.
 *
 * {@code Navigator} is the <em>Context</em> from the chapter's example. It
 * holds a {@link DirectionGenerator} strategy and delegates to it, so the same
 * Navigator can produce driving or transit directions just by swapping the
 * strategy — without changing this class.
 *
 * Complete the constructor, the setter, and {@code getDirections} so they store
 * and use the strategy. Edit only this file (and {@link TransitDirections}).
 *
 * Relevant reading: 12.3.1. Strategy.
 */
public class Navigator {

  private DirectionGenerator generator;

  /**
   * Creates a Navigator that uses the given strategy.
   *
   * @param generator the direction-generating strategy to start with
   */
  public Navigator(DirectionGenerator generator) { // CONSTRUCTION HEADER
    // TODO: store the strategy in the field.
    // SOLUTION:
    this.generator = generator;
  }

  /**
   * Switches to a different strategy.
   *
   * @param generator the new direction-generating strategy
   */
  public void setDirectionGenerator(DirectionGenerator generator) { // METHOD HEADER
    // TODO: replace the current strategy.
    // SOLUTION:
    this.generator = generator; // field 'generator' is now pointing to whatever object instance was passed in by the caller
    // doesn't necessarily have to be the same as the previous strategy, the object just has to have implemented interface
    // DirectionGenerator
  }

  // NOTE! You might want to check out if 'generator' is pointing to null and not an object.
  // ======================================================================================================================
  // Because yes method header says: (DirectionGenerator generator) --> the compiler says that either a null reference
  // OR a reference to an object whose class implements DirectionGenerator interface, will still compile.

  // ISSUE: If the field 'generator' is pointing to null, a NullPointerException will be thrown when code tries to use it
  // either by calling a method on it or accessing a file on it (like below). Hence, for precaution, it's best to put a
  // check for null.

  // ALTERNATE SOLUTION 1: Throw an exception to fail the program right away instead of throwing
  // if (generator == null) {
  //      throw new IllegalArgumentException("DirectionGenerator must not be null.");
  // } this.generator = generator

  // WHY THROW EXCEPTION, WHY NOT JUST LET NULLPOINTEREXCEPTION BE THROWN LATER?
  // ======================================================================================================================
  //   --> Having a custom exception check lets the program fail faster and helps you easily debug because you know
  //       the exact line where a bad input entered the object, the stack trace points to the exact bad call.
  //   --> VS. If we just let NullPointerException throw later, you have to trace backward to figure out where this.generator
  //       became null making it harder to debug.


  // ALTERNATE SOLUTION 2: Return the method early (keep the existing strategy if null is passed)
  // if (generator == null) {
  //      return;
  // } this.generator = generator


  /**
   * Returns directions to {@code destination} by delegating to the current
   * strategy.
   *
   * @param destination where to go
   * @return the directions produced by the current strategy
   */
  public String getDirections(String destination) {
    // TODO: ask the current strategy for the directions and return them.
    // SOLUTION:
    String directions = generator.getDirections(destination);
    return directions;
  }
}

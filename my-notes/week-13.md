# Week 13 - Extra Notes & Gotchas

## 13.1. What is refactoring?
- **Refactoring:** Changing how the code is structured inside while still ensuring that the overall behavior is still
the same (existing tests continue to pass).
  - Light refactoring = renaming variables, fixing indentation, or aligning braces -> improving readability!
  - Heavier refactoring = making implementation changes (e.g., extracting a long method into smaller helper methods) to
  make things clearer/less complex.
  - **VS. adding a feature = this changes what the code does and its behavior!**

## 13.2. Extract Method
"Extract Method" names the process of creating a new helper method from existing lines of code - there is no such thing
as an `extract()` method that you call in order to do the work for you! You manually move lines around into helper methods!
- **Visibility of helper methods = `private` / `static` (if no instance fields required)** because they are typically
internal details that no one needs see.
- MAJORITY of the time though these helpers will be `private static...`

## 13.3. Change Method Declaration
Changing how a method's declaration looks (such as adding, removing, reordering, or retyping parameters, changing the
return type, or updating visibility - **changing anything in the method header**) without changing what the method
fundamentally does.

## 13.4. Encapsulate Fields
Changing access modifiers on your instance variables (or any other variables (static, class), it's just typical for most
variables to be instance variables) - introducing getters and setters aas needed to provide appropriate access to your 
data, and updating any client or implementation code to use the getters and setters where the data was directly accessed 
previously.
- **Client code = any code outside a class or method that uses it (often includes `main` as well as other classes and
methods)**

## 13.5. Split Loop
Splitting up loops so that computations can happen independently, otherwise having all computations in a single loop can
make it hard for us to break the method down into helper methods (Extract Method). You typically have to duplicate the
loop and trim each loop body down to its own task.
- **HOWEVER,** even after splitting the loop, variables declared above the loop in the enclosing method still keep the
loops coupled together since both loops still share the outer method scope and those variables (they could update the same
accumulator, but even if they don't, they still hold the same local state). 
- **SOLUTION** --> this is where the next refactoring technique will help us...

## 13.6. Slide Statements
Cutting and pasting statements (variable declarations, initializations, or setup steps) to group related logic (e.g.,
moving declarations of accumulator variables so that they are defined immediately before each of their corresponding 
accumulator loops rather than all the loops sharing all the accumulators even though they might not be
relevant).
- **HOWEVER,** you can only slide a statement as far as allowed without changing behavior or breaking dependencies 
(for example, a variable must still be declared/initialized before it is read, and statements with side effects cannot 
cross lines that depend on their order).
- **Combining both refactoring by splitting loops + slide statements helps us achieve extracting methods!**

## 13.7. Replace Constructor with Builder
Refactoring existing constructor-based object creation into the **Builder creational design pattern (WEEK 12 DESIGN PATTERNS)**.

## 13.8. Replace Constructor with Factory Method
Refactoring existing constructor-based object creation using a factory method by first changing the constructor to 
`private` and then adding a `static` method that calls the constructor and returns the new object.
```java
public class User {
  private final String email;

  private User(String email) { // Made constructor private
    if (email == null || email.isBlank()) {
      throw new IllegalArgumentException("Email required");
    }
    this.email = email;
  }

  public static User fromEmail(String email) { // Factory method that creates the object
    return new User(email);
  }
}
```
**BENEFITS:**
  1. Hides object creation details from the caller and so all they need to do is call the static factory method instead
  of creating the object themselves.
```java
// Instead of:
Duration d = new Duration(900);

// Client code calls:
Duration d = Duration.ofSeconds(900);
```
  2. Gives you flexibility in naming the method to explain how or why the object is being created, unlike constructors
  that only use the class name.

## Week 13 Exercise Notes
**Use `.0` on numbers when dividing (or writing fractions) if you want decimal math, and leave everything else simple.**
For example:
- `(fahrenheit - 32) * 5.0 / 9.0` --> `.0` on `5.0` and `9.0` makes the division clearly decimal, while 32 stays clean. 
- If there's no division—like `celsius * 9 + 32`—you don't need `.0` on every number just because one variable is a `double`.


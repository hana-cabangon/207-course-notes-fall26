# Week 5 - Extra Notes & Gotchas

## 5.3.3. Integer Caching
When you write Integer a = 100;, Java uses autoboxing—it calls Integer.valueOf(100) under the hood to turn the primitive int 100 into an Integer object.

Inside Integer.valueOf(int i), Java keeps a pre-created cache of Integer objects for numbers from -128 to 127 (matching the signed byte range):

- 100 is inside [-128, 127]: Integer.valueOf(100) returns the same cached object both times. So a and b point to the exact same object in memory, making a == b evaluate to true.

- 200 is outside [-128, 127]: Integer.valueOf(200) creates two separate Integer objects on the heap (c and d). Even though both hold the value 200, their memory addresses are different, so c == d evaluates to false.


## Week 5 Exercise Notes
**Should you have a constructor or no constructor?**
- **No constructor:** Java generates a default no-arg constructor. Instance variables either get initialized in their declaration or automatically receive Java's default values (0, false, null, etc.).
- **With a constructor:**
  - Initialize in the field declaration when all instances should start with the same value (or clean default).
  - Pass arguments into the constructor when starting values depend on each instance (or when setup/validation is needed).


**When comparing Integers** -> Use `java.util.Objects.equals(a, b);` to avoid `NullPointerException`


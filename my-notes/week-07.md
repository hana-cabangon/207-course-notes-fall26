# Week 7 - Extra Notes & Gotchas

## 7.2. The Java Collections Framework (JCF)
- `Collection` interface outlines all the shared operations for managing a group of elements (such as `add`, `remove`, `size`, and `contains`), without fixing order or duplicate rules.
- Sub-interfaces (`List`, `Set`, `Queue`) refine those rules, while `Map` maps keys to values via its own `Map` interface.
- Implementation classes (`ArrayList`, `HashSet`, `TreeSet`, `HashMap`) provide concrete data structures with different speed and ordering trade-offs.
- Generics (`<String>`, `<String, Integer>`) restrict elements to object/reference types (no raw primitives like `int`; use wrapper classes like `Integer`).
- JCF groups these interfaces, concrete implementations, `Iterable`/`Iterator` support, and helper utilities (like `Collections`) into one framework—not all built-in Java classes.
  
In Java, concrete classes don't usually write `implements Collection` directly—instead, they implement sub-interfaces like List, Set, or Queue (which extend Collection), or extend an abstract base class like AbstractList, AbstractSet, or AbstractQueue.


##  7.2.2. Set
- When using `.add()` on a `Set`, it rejects adding duplicate values and returns `false`.
```java
public static void main(String[] args) {

    // Declare a TreeSet of Strings, and try to add some elements.
    TreeSet<String> s = new TreeSet<>();
    s.add("hello");
    s.add("silly");
    // We can look at the return value of add to see if the operation
    // succeeded.
    System.out.println(s.add("goodbye!"));
    // We won't be able to add this String a second or third time.
    System.out.println(s.add("silly"));
    System.out.println(s.add("silly"));
```


##  Week 7 Exercise Notes
**What each interface needs to implement...**
- `Iterable<E>` must implement `iterator()`
- `Comparable<T>` must implement `compareTo()`
- `Comparator<T>` must implement `compare()`
- `Comparable<? super T>` must implement `compareTo()` either inherited from parent or overridden by child

### What You Do Need to Know Without Looking It Up

Focus your memory on the small set of core methods and rules that show up constantly in code-reading and implementation problems:

* **`Iterable<E>` vs. `Iterator<E>`:** `iterator()` returns an `Iterator<E>`, which uses `hasNext()` and `next()`. (Very common in exercises like `Iterable Week`.)
* **`Comparable<T>` vs. `Comparator<T>`:** `compareTo(T other)` (one argument, returns negative/zero/positive `int`) vs. `compare(T a, T b)` (two arguments, returns `int`).
* **Core `List` / `Set` / `Map` behavior:**
    * **`List` (`ArrayList`):** `add`, `get(index)`, `remove`, `size`, `contains` (ordered, index access, allows duplicates).
    * **`Set` (`HashSet`, `TreeSet`):** `add` (returns `false` if duplicate), `remove`, `size`, `contains` (no duplicates; `TreeSet` sorts elements).
    * **`Map` (`HashMap`):** `put(key, value)`, `get(key)` (returns `null` if missing), `containsKey(key)`, `size`.

**Exercise 7 Goal**
- Implement the class so that we can run an enhanced for-loop on it `for (ElementType variableName : iterableObject)`
instead of using the typical indexing for-loop.

**Why we can't have both interfaces `Iterable<String>` and `Iterator<String` both implemented by parent class `Week`**
Outer loop starts: currentIndex begins at 0 ("Sunday"), and the outer loop reads "Sunday".

Inner loop runs over the same Week: It steps currentIndex from 0 all the way up to 7 ("Sunday" through "Saturday").

Inner loop finishes: currentIndex is now sitting at 7 on that shared Week object.

Outer loop tries its 2nd step: It checks hasNext() (currentIndex < 7), sees 7 < 7 is false, and exits early—skipping "Monday" through "Saturday" on the outer loop.

Because both loops share that single currentIndex field instead of each loop having its own DayIterator instance, the inner loop's progress wipes out the outer loop's place.

- Yes—that captures it cleanly. Each start of the inner loop gets its own DayIterator object with its own currentIndex field (0 $\rightarrow$ 7), leaving the outer loop's DayIterator object and its own currentIndex completely untouched.



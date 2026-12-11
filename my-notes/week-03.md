# Week 3 - Extra Notes & Gotchas

## 3.1.1. Abstract classes
If a class has any `abstract` methods (or is meant to be abstract so it cannot be instantiated directly), you must
include the `abstract` keyword in the class header. If there is no `abstract` keyword, the class is a regular concrete
class by default.
- In the following example, `NonAbstract` is just the class name, not a keyword, don't get confused!
```java
class NonAbstract extends AbstractClass{
    void something(){
        ...   // Method body here!
    }
}
```
## 3.2. Interfaces
- **Interfaces define a contract, not an object:** You cannot instantiate an interface directly (`new Edible()` is
invalid); classes implement it to fulfill the contract.
- **Watch out for access modifiers when implementing:** The original `Corn` example shows `void eat()` with
package-private access, which fails to compile because `Edible.eat()` is implicitly `public`—so `public void eat()`
is required in the class.
  - `@Override` is optional for both implementing interface methods and overriding existing methods, but writing it is a
  great safety check against signature typos.
  - Standard **methods** in an interface are implicitly `public` (and `abstract` when unimplemented), aside from
  `private` helper methods introduced in Java 9+. 
    - A `default` interface method provides a fallback implementation, not a lock! Implementing classes can still
      override it whenever custom behavior is needed.
  - All **variables/fields** in an interface are implicitly `public`, `static`, and `final`.
```java
class Corn extends Plant implements Edible, Washable {
    public void eat() { // fixed it to be `public` here
        ...    // Our implementation here!
    }
    
    // Overriding the default wash method BUT remember to type public since it was public in the interface
    @Override
    public void wash() {
        System.out.println("Thoroughly washing the corn...");
    }
}
```

## 3.3.1. Constructors with super
- **Parent runs first:** A subclass constructor always runs a parent constructor first (as the very first statement) so
inherited fields are initialized before subclass fields. 
- **Implicit super() vs. error:** If you don't write a super(...) call, Java inserts super() (zero arguments). 
  - That compiles ONLY if Parent has a zero-argument constructor (including the automatic default constructor Java
  provides `NoArgParent()[]` when Parent defines no constructors at all).
  - If Parent only has constructors that require arguments, you must explicitly call super(args) on line 1
  of the subclass constructor.
```java
// 1. Implicit super() call (works because Parent has a no-arg constructor)
class ParentImplicit {
    int baseValue = 10;
}

class ChildImplicit extends ParentImplicit {
    int extraValue;

    public ChildImplicit(int extra) {
        // Java implicitly inserts super(); here as the first line
        this.extraValue = extra;
    }
}

// VS.

// 2. Compiler error -> fixed with an explicit super(...) call
class ParentWithArgs {
    int baseValue;

    public ParentWithArgs(int baseValue) {
        this.baseValue = baseValue;
    }
}

class ChildBroken extends ParentWithArgs {
    int extraValue;

    public ChildBroken(int extra) {
        this.extraValue = extra;
    }
}

class ChildFixed extends ParentWithArgs {
    int extraValue;

    public ChildFixed(int base, int extra) {
        super(base); // Must be first line; passes argument to ParentWithArgs(int)
        // super() -> this implicit super() fails because ParentWithArgs has no zero-arg constructor
        this.extraValue = extra;
    }
}
```

## 3.6.1. Being comparable enables sorting
- `Comparable<T>` is built into `java.lang`; you implement it on your own class and define `compareTo` so 
`Arrays.sort(array)` can compare instances of your class and sort them automatically.
  - `Arrays.sort` delegates ordering decisions directly to `compareTo`, so whatever comparison logic `compareTo` defines is 
  the exact order `Arrays.sort` produces.
  
**NOTE! All elements in the array must be mutually comparable/within the same class.**
```java
        System.out.println(md1.compareTo(md2)); // -6 -> Compares only months! Only if the months are equal then it compares days.
        System.out.println(md2.compareTo(md1)); //  6
        System.out.println(md2.compareTo(md3)); //  0
```

## 3.7. Comparator
- `Comparator<T>` (`java.lang`) and `Comparable<T>` (`java.util`) are INTERFACES
- `Comparable<T>` gives a class one default ordering (`compareTo`).
- `Comparator<T>` lets you write multiple custom orderings (`compare`) as separate classes.
  - Create as many separate `Comparator<Task>` classes as you need (`PriorityComparator`, `NameComparator`, and so on), each
  with its own `compare(Task t1, Task t2)` method.
```java
// COMPARABLE:
class Task implements Comparable<Task> {
    // Only ONE compareTo allowed inside Task, Java will raise an error if more are created
    public int compareTo(Task other) {
        return Integer.compare(this.prioritiy, other.priority); // one sorting rule allowed
    }
}

// VS.

// COMPARATORS:

// Separate class #1 -> sorts by priority
class PriorityComparator implements Comparator<Task> {
    public int compare(Task t1, Task t2) {
        return Integer.compare(t1.priority, t2.priority); // can create multiple sorting rules (this and below)
    }
}

// Separate class #2 -> sorts by name
class NameComparator implements Comparator<Task> {
    public int compare(Task t1, Task t2) {
        return t1.name.compareTo(t2.name);
    }
}
```

## 3.7.1. When to use Comparable vs. Comparator?
- `compareTo(T other)` (`Comparable`): It is an **instance method** called on one object (`this`) with one other object
passed in (`a.compareTo(b)`). Because it lives inside the class, it naturally compares `this` against `other`.
  - **If you control the class:** You can edit its body to implements `Comparable<T>` and write `compareTo` as its
  built-in default ordering (and still add Comparator classes whenever you want extra sort rules).
```java
import java.util.Arrays;

class Movie implements Comparable<Movie> {
    String title;
    int year;

    Movie(String title, int year) {
        this.title = title;
        this.year = year;
    }

    @Override
    public int compareTo(Movie other) {
        return Integer.compare(this.year, other.year);
    }

    @Override
    public String toString() {
        return title + " (" + year + ")";
    }
}

class Main {
    public static void main(String[] args) {
        Movie[] movies = {
            new Movie("Arrival", 2016),
            new Movie("Dune", 2021),
            new Movie("Inception", 2010)
        };

        Arrays.sort(movies); // Uses Movie.compareTo(...)
        System.out.println(Arrays.toString(movies));
    }
}
```
**NOTE!** Calling `.sort` calls `.compareTo` behind the scenes, so we implement `.compareTo` yet call `.sort`

- `compare(T o1, T o2)` (`Comparator`): It takes two objects explicitly (`comp.compare(a, b)`) and lives on a separate
object—it doesn't need this to be one of the items being sorted.
  - **If you don't control the class:** You can't add `compareTo` to the class body, so you write a separate 
  `Comparator<T>` class that takes two objects `(o1, o2)` from the outside.

```java
// You DO NOT edit Movie.java (pretend someone else wrote it)
class Movie {
    String title;
    int year;

    Movie(String title, int year) {
        this.title = title;
        this.year = year;
    }
}

// You DO create and own this NEW class, so you write "implements Comparator<Movie>" here
class MovieYearComparator implements Comparator<Movie> {
    @Override
    public int compare(Movie m1, Movie m2) {
        return Integer.compare(m1.year, m2.year);
    }
}
```
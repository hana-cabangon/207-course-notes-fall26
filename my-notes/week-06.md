# Week 6 - Extra Notes & Gotchas

##  Chapter 6: Generics
- **Generics** let you write a class, interface, or method using a type placeholder (commonly `T` for "Type"), and then
plug in the real type like `Integer` or `String` when you use it.
  - Example: `List<T>` becoming `List<Integer>`
- Generics are another major reason wrapper classes and autoboxing matter in Java because Generics require reference types.
- **Generic Benefit:** Generics let the compiler track the element type so you don't have to write explicit casts wehn
reading values out.
```java
Box<Integer> intBox = new Box<>(); // compiler infers the new Generic is type Integer bc of the reference type
intBox.set(123); // autoboxes primitive 123 into an Integer via Integer.valueOf(123)
Integer value = intBox.get(); // Receives the stored Integer value via 'get()' and stores it into 'value'
```
- **Boxing (`int` --> `Integer`) = `Integer.valueOf(<primitiveInt>)`**
- **Unboxing (`Integer` (e.g., `x`) --> `int`) = `x.intValue()`**


##  6.2. bounded type parameters
- `T extends Comparable<T>`: `Dog` must implement `Comparable<Dog>`.
- `T extends Comparable<? super T>` **(allows: `Dog` can implement `Comparable<Dog>` **OR** inherit comparison capability from
  a supertype like `Comparable<Animal>` (or even `Comparable<Object>`).

Comparable<T> requires a Comparable parameterized by T itself (Comparable<Dog>).

Comparable<? super T> accepts a Comparable parameterized by T or any supertype of T (Comparable<Dog> or Comparable<Animal>).



Why does a library author write ? super T here instead of just Comparable<T>?

You have a base class with ordering: Suppose Employee implements Comparable<Employee> (maybe sorting by employee ID or hire date).

You have a subclass: Manager extends Employee. Manager does not implement Comparable<Manager> separately—it already has everything Employee needs to compare two Managers.

You call findMin on List<Manager>:

With <T extends Comparable<T>>, findMin(managers) fails to compile because Manager is not Comparable<Manager>.

With <T extends Comparable<? super T>>, findMin(managers) compiles because Employee (a supertype of Manager) implements Comparable<Employee>.

Your Goal Right Now
When using Collections.sort / List.sort: You do not write ? super T at the call site—you just pass your List<Dog> or List<Manager>. Understanding ? super T explains why the compiler lets that work when the Comparable is on the superclass.

When writing your own generic methods/classes: You only write <T extends Comparable<? super T>> if you are designing a generic method/structure that compares T items and want it to accept subtypes whose Comparable lives on a parent class. For most everyday coursework, <T extends Comparable<T>> (or just using Comparator<? super T>) is already enough to understand the concept.


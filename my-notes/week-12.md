# Week 12 - Extra Notes & Gotchas

## 12.1. What is a Design Pattern?
- **Design pattern vs. anti-pattern:** A **design pattern** is a proven structural blueprint for a common programming 
problem (essentially just applications of underlying principles such as CA or SOLID etc.); an **anti-pattern** is a 
common but less convenient/flawed way of handling a problem that can be improved by **refactoring** (such as into a 
design pattern).
  - **Refactoring:** Restructuring existing code internally without changing what it does externally (its behavior/output
  stays the same).


## 12.2. Creational Patterns
Patterns that abstract and structure object creation so code avoids tight coupling, hard dependencies on concrete 
classes, and large or rigid constructors.

**12.2.1. Factory**

Centralizes object creation in a factory so caller code uses a shared abstraction (interface or superclass) rather than 
scattering concrete `new` calls everywhere (e.g., calling `new ClassA()` inside `ClassB` creates a `ClassB` $\rightarrow$
`ClassA` dependency).
- **Simple Factory:** Uses a method (often `static`) with conditional logic (`switch` or `if/else` checking one value 
against exact cases) to return a concrete type as the shared abstraction; **adding a new type means modifying that 
conditional logic.**
```java
Shape s = factory.getShape("Circle"); // passes a String of the class name
```
- **Abstract Factory:** Defines an abstract factory with concrete factory subclasses (e.g., `CircleFactory`, 
`SquareFactory`) so you pick/instantiate the factory first and the creation call itself has no `switch`/`if`; in full 
form, creates a **family of related objects**.
  - However for a small program, or a straightforward lookup (like parsing a shape string or creating a single object 
  type), writing a whole hierarchy of factory classes is overkill—extra boilerplate and more files to navigate.
```java
ShapeFactory factory = new CircleFactory(); // chosen factory
Shape s = factory.getShape(); // already knows to make a Circle
```


**12.2.2. Builder**

Instead of cramming everything into one giant constructor or messy assembly block all at once, the Builder pattern lets 
you build a complex object step by step, piece by piece, and then call a final method to get the finished result.
- **Builder:** You first create an empty `.Builder()` object in memory and then add in the fields one by one in any order, then call method `build`
and it creates the object for you.
```java
Request request = new Request.Builder() // picks the builder designed specifically to construct a `Request`
                .url(String.format("%s/grade?username=%s", API_URL, username))
                .addHeader(TOKEN, getAPIToken())
                .addHeader(CONTENT_TYPE, APPLICATION_JSON)
                .build();
```
- **No Builder:** You have to create the new object and pass every field in on the spot, which can be confusing especially
if you get the order of the parameters wrong etc.
```java
Request request = new Request(url, token, type, timeout, retries, cache, userAgent);
```


## 12.3. Behavioural Patterns
Patterns that focus on how objects interact and communicate.

**12.3.1. Strategy**

If you have different classes implementing the same shared methods from an interface and want to use them interchangeably
in a class, declare a field of that interface type and pass in an object that implements it.
```java
public class Navigator {

    private DirectionGenerator generator; // class variable `generator` points to an object instance that implements DirectionGenerator interface.

    public Navigator(DirectionGenerator generator) {
        this.generator = generator;
    }

    public String getDirections(String destination) {
        return generator.getDirections(destination); // runs method getDirections on the object `generator` points to.
    }
}
```

**12.3.2. Observer**

When an object's state changes and multiple parts of the program need to react—such as a `View` updating when its `ViewModel`
changes—the Observer pattern defines a one-to-many notification without tight coupling. The observed object notifies its registered listeners without needing to know the specifics of each observer.
- `ViewModel` (Observable): Holds state and a `PropertyChangeSupport` helper; when updated (e.g., by a Presenter), it 
calls `firePropertyChanged()` to notify all registered `PropertyChangeListener`s without hardcoding specific views.
- `View` (Observer): Implements `PropertyChangeListener` and reacts inside `propertyChange(PropertyChangeEvent evt)` by 
reading the updated state and refreshing the UI.


## 12.4. Structural Patterns
Patterns that focus on how classes and objects are combined to form larger systems; how components are connected and organized.

**12.4.1. Façade**

Provides a simple, unified client-facing class that hides a complex subsystem behind straightforward methods. Instead of
working with multiple subsystem classes directly, callers invoke methods on the façade, which delegates each call to the
appropriate internal subsystem object (e.g., `EmployeeFacade` delegating to `PayCalculator`, `HourReporter`, and 
`EmployeeSaver` after splitting responsibilities for SRP). Builders or other creational patterns can also help assemble 
the façade's internal components cleanly.


**12.4.2. Adapter**

If you have an existing class that implements an interface, it's hard to reuse it for different context/make it implement
another interface. An **adapter** class translates between the expected interface and the existing one.

- **Legacy class:** Existing class we want to adapt to fit a new interface without changing it.
- **Adapter via inheritance:** The adapter extends the legacy class and implements the target interface.
- **Adapter via delegation:** The adapter implements the target interface and holds a legacy object in a field to delegate
calls to it.



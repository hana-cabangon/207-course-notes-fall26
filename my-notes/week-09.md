# Week 9 - Extra Notes & Gotchas

## 9.2.1. SRP (Single Responsibility Principle)
**Core rule:** Group what changes for the same reason, and separate what changes for different reasons. You must abide
by SRP meaning a class should serve one source of change (one stakeholder or tightly aligned business function) so 
if you were to tweak implementation later, unrelated teams don't collide with these changes.

- **"One reason to change"** means the class is tied to one source of change (one stakeholder group or one business function), 
so changes requested by two different teams or reasons should not land in the same class.

- **Coupling** measures how strongly one class or module depends on another.
  - **Low/Loose Coupling (Good):** Class A interacts with Class B through a clean, narrow interface or abstraction. Class B can
  change internally without breaking Class A.
  - **High/Tight Coupling (Bad):** Class A relies heavily on Class B's internal details, concrete implementation, or exact
  structure. Changing Class B often forces changes in Class A.

## 9.2.2. OCP (Open/Closed Principle)
OCP extension means --> Writing a new subclass, new interface implementation, or new strategy/helper object that plugs into an existing 
abstraction/extension point without editing already-working classes. For adding new behavior, you generally create a
new .java file for the new class rather than editing the existing .java file that is already working.
- **Polymorphism:** Two or more different classes can be treated through the same type/interface, and each class runs its
own version of the shared method when called.
- **Composition:** One class contains a reference to another object as a field (a "has-a" relationship) and delegates work
to that object rather than inheriting everything from a parent class.

**How to achieve OCP:**
You must satisfy OCP when designing/structuring your code implementations so that you have the ability to go back in and
make changes (adding behaviors, extending) without editing the working code or else you rick breaking the existing behavior.
1. **Subclassing:** Create a new subclass via `extends` to override or add behavior without modifying the parent class.
2. **Polymorphism:** Create an interface with shared methods so that different object types can use them.
```java
// The following code violates OCP because it's hardcoded to DVDs and Books, doesn't allow extension!

class CheckoutService {
    int getLoanDays(Object item) {
        if (item instanceof Book) {
            return 21;
        } else if (item instanceof DVD) {
            return 7;
        }
        return 0;
    }
}
```
3. **Composition:** (just a variation of plugging behavior in): Instead of a class hardcoding logic or if / else checks 
inside itself, it holds a helper/policy object (usually typed as an interface) and delegates to it—so you can add a new 
helper class later without editing the original class.

## 9.2.3. LSP (Liskov Substitution Principle)
A subclass is substitutable for its superclass if it can be used wherever the superclass is expected without breaking
program behavior or the parent's contract.
- **Violation example (`Penguin`):** `Bird` defines `fly()`, and `Penguin` overrides `fly()` to throw an exception
because it cannot fly. Code expecting a `Bird` to fly breaks when given a `Penguin`.
- **Valid example (`Eagle`):** `Eagle` can be used anywhere a `Bird` is expected and either keeps `fly()` or refines
how it flies while still honoring the expected `fly()` behavior.

## 9.2.4. ISP (Interface Segregation Principle)
Design smaller, more focused interfaces that expose only what each client actually needs, so implementing classes do not
have to write dummy methods or depend on irrelevant behavior.

## 9.2.5. DIP (Dependency Inversion Principle)
High-level logic and low-level details both depend on an abstraction (like an interface) rather than high-level code
depending directly on concrete classes. Inverting the dependency this way—and keeping the interface and expected behavior
stable—lets both sides change more independently without breaking each other.
- Before DIP, high-level logic depended directly on low-level details. With DIP, you flip ("invert") that setup so both
high-level logic and low-level details depend on an abstraction (like an interface) instead of high-level code depending
directly on low-level code.
- **Since nothing points to low-level anymore...** we can freely tweak its implementation of the interface without
affecting high-level!

**In DIP, high-level vs. low-level is about business policy vs. implementation details, not superclass vs. subclass.**
- **High-level module / class:** Holds the core business rules, workflow, or policy (what the system is trying to
achieve—for example, processing a loan, grading an exam, or managing library checkouts).
- **Low-level module / class:** Handles concrete technical or operational details (how data is saved to a file or
database, how a notification is sent, or how a specific format is parsed).

**Spot the violation by** looking at fields, parameters, and new expressions inside high-level classes—not just the
implements keyword on the class declaration line.
- If a high-level class holds or instantiates a concrete low-level class (new ConcreteThing()) instead of coding to an
interface (InterfaceType), flag it as a DIP violation.
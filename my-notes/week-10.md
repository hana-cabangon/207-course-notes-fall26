# Week 10 - Extra Notes & Gotchas

## Chapter 10: Introduction to layered architecture
**"Low coupling, high cohesion"**
- **Coupling (outward looking):** the extent at which two classes are dependent on one another (high coupling = high 
dependency and vice versa).
  - **Low cohesion (code smell):** A class or method bundles unrelated or loosely connected tasks together (for example,
  a class that parses CSV files, runs tax calculations, formats HTML reports, and sends emails). Low cohesion usually 
  makes code harder to read, reuse, test, and maintain.


- **Cohesion (inward looking):** how closely related and focused the responsibilities, fields, and methods inside a 
single class or method are to one another.
  - **High cohesion (good):** Everything in the class or method belongs to one clear, unified responsibility. Methods 
  share relevant state/purpose, and the class has a single, easy-to-state job.


## 10.2. Layers and coupling
- **Entities (domain models) = high-level:** Represent core domain state/rules independent of UI and database layers.
- **Low-level layers = closer to I/O (Input/Output) & external details:** Event listeners live in the UI layer to catch 
user events and delegate inward, keeping I/O mechanics separate from core domain logic.


## 10.3. Model View Controller (MVC) architecture pattern
- **Entities (domain models) =



### MVC vs. MVP (High-Level Notes)
- **MVC (Model-View-Controller):**
  - The **View** and **Model** communicate directly (the Model notifies the View of changes, and the View calls getters on the Model to update the UI).
  - **Problem:** Creates **tight coupling** and **circular dependencies** between the View and Model, making UI and domain logic harder to test and maintain independently.

- **MVP (Model-View-Presenter):**
  - The **Presenter** acts as a strict middleman—the **View** and **Model** never depend on or talk directly to each other.
  - **Flow:** View catches user event $\rightarrow$ notifies Presenter $\rightarrow$ Presenter updates Model $\rightarrow$ Model notifies Presenter $\rightarrow$ Presenter calls methods on the View to refresh the UI.

- **Why MVP Solves MVC's Issue:**
  - Breaks the direct link and circular dependency between **View** and **Model**, resulting in **lower coupling** and **easier unit testing** (you can test the Presenter and Model without needing a real UI).


- **Presenter ≠ interface by definition:** It's a mediator class (though a **View interface** is often used alongside it for testability).
- **Real fix:** Eliminates direct **View ↔ Model** references and circular dependencies by making the **Presenter** handle the coordination between them.


- **MVP vs. DIP:** MVP breaks direct **View ↔ Model** coupling via a **Presenter** middleman, while **DIP** specifically means high- and low-level modules depend on **abstractions (interfaces)** rather than concrete implementations.
- **Exam tip:** Don't say "Presenter = DIP" just because it's a middleman; say that MVP decouples View and Model via a Presenter, and abstractions/interfaces are what apply DIP.





# Design Principles, Layered Architecture & MVC vs. MVP (PRODUCED BY GEMINI)

## 1. Coupling vs. Cohesion
- **Coupling:** How strongly one class/module depends on another (outward dependency).
  - **Low coupling (goal):** Classes rely on stable abstractions/interfaces rather than concrete details, making changes safer and independent.
- **Cohesion:** How closely related and focused the responsibilities, fields, and methods *inside* a single class or method are (inward unity).
  - **High cohesion (goal):** One clear, unified purpose per class/method (aligns closely with **SRP**).
  - **Low cohesion:** Bundles unrelated tasks together, hurting readability, reuse, and testing.

---

## 2. Dependency Inversion Principle (DIP)
- **Core rule:** High-level policies (core business/domain logic) and low-level details (I/O, UI, databases, external services) must **both depend on abstractions** (interfaces), rather than high-level code depending directly on low-level concrete classes.
- **Practical check:** Mentioning another class is **not** automatically a DIP violation (e.g., passing data objects like `String` or an `Order` model). It becomes a violation when high-level logic directly references or instantiates (`new ...`) a **lower-level concrete implementation** instead of using an abstraction.

---

## 3. Policies, I/O & Layered Architecture
- **I/O (Input/Output):** How a program receives data from outside (user events, files, network, database reads) and sends data/effects out (UI updates, file/database writes, responses).
- **Policy levels (by distance from I/O):**
  - **High-level policies:** Far from I/O; represent core business rules and domain state (e.g., book-hold rules, overdraft limits, domain **entities**). Must stay free of UI and database dependencies.
  - **Low-level policies:** Close to I/O; handle technical/interaction mechanics (e.g., **event listeners**, UI rendering, file/DB/network access).

### Clean Architecture (4 Layers, High → Low Policy)
1. **Entities:** Core domain data and enterprise business rules (highest-level).
2. **Use Cases:** Application-specific business rules for user interactions (medium-level).
3. **Interface Adapters:** Converts data between use cases/entities and external formats (`Controller`, `Presenter`, `ViewModel`; lower-level).
4. **Frameworks & Drivers:** External I/O details such as UI `View` and database/network code (lowest-level).

---

## 4. Roles: Model, View, Controller & Presenter
- **Model:** Represents problem-domain data/state (e.g., entities) and data storage access.
- **View:** Renders the UI and captures user interactions via **event listeners**.
- **Controller (MVC):** Handles user event flow, manipulates the Model, and decides which screen to display.
- **Presenter (MVP):** Acts as a mediator class coordinating between View and Model so View and Model do not reference each other directly.

---

## 5. MVC vs. MVP (and Why MVP vs. DIP Differ)
- **Circular dependency:** A two-way dependency loop (`A <-> B`) where each side depends on the other.
- **MVC:** View and Model interact directly (Model notifies View; View calls getters on Model and Controller coordinates screens) $\rightarrow$ tighter coupling and circular View–Model dependencies.
- **MVP:** **Presenter** acts as a middleman class so **View** and **Model** do **not** talk directly to each other $\rightarrow$ breaks the View–Model loop and improves testability and modularity.
- **MVP vs. DIP:**
  - **MVP** breaks direct View–Model coupling by routing communication through a **Presenter** mediator class based on inputs/updates from both sides.
  - **DIP** is specifically about **depending on abstractions (interfaces)** rather than concrete implementations—a middleman class alone is not the same thing as inverting dependencies through abstractions.

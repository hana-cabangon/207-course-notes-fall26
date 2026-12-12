# Week 11 - Extra Notes & Gotchas

## 11.4. Our CA Engine in Action
- **Clean Architecture flow:**
    1. User interacts with **View** $\rightarrow$ event/input reaches **Controller**.
    2. **Controller** bundles input into **Input Data** and calls **Input Boundary** (implemented by **Use Case Interactor**).
    3. **Use Case Interactor** reads/writes via **Data Access Interface** (implemented by **Data Access** $\leftrightarrow$ **Database**) and runs business logic using **Entities** and **Input Data**.
    4. **Use Case Interactor** creates **Output Data** and passes it through **Output Boundary** (implemented by **Presenter**).
    5. **Presenter** updates **View Model** using **Output Data**, and **View** reflects the update to the user.

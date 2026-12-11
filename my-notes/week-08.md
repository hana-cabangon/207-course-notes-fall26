# Week 8 - Extra Notes & Gotchas

## Week 8 Exercise Notes

**Q1 NOTE: A class can be `abstract` yet not have an `abstract` method!**
- If a class has `abstract` methods = `abstract` class
- If it doesn't make sense to instantiate the parent class = `abstract` class
  - E.g., It doesn't make sense to reference just an `Item`, you'd want to be more specific such as referencing
  a `Book`, `DVD`, `ReferenceItem` (item that can't be borrowed) -> makes more sense to instantiate subclasses!
- If it makes sense to instantiate = non-abstract class
  - E.g., We have parent class `BankAccount` with subclass `SavingsAccount`. Now it's totally feasible to create a
  `BankAccount` because a standard bank account is already a complete, usable thing on its own—you don't need to make it
  abstract just because a more specialized subclass exists.

**Q3 ANSWER: Lightweight use-case format...**
- **Name:** Reserve an available study room at a particular time (shorten this for brevity) --> BETTER: Reserve a room.
- **Primary actor:** Student booking room.
- **Preconditions:** 
  - Student has already signed in.
  - Student has already selected a room, date, and time.
- **Trigger:** The student asks the system to reserve the room they have selected.
- **Success outcome:** The room is recorded as reserved for the student at the chosen date and time, the room is no
longer available for that time slot, and the student receives confirmation.
- **Main success scenario:**
  - #1 The student finds a room, selects the date/time, and requests to reserve it (This is alr mentioned in the
  precondition, make it more specific) --> BETTER: The student asks to reserve the selected room for the chosen date and time.
  - #2 The system verifies that the room is available at that time.
  - #3 The system then records the room as reserved under the Student's name.
  - #4 The system notifies the student that the reservation was successful.
- **Extensions:**
  - #2a The room is already booked.
    - i. The system explains that the reservation cannot be submitted.
    - ii. The system does not create a request, and the use case ends.
  - #3a The system cannot record the reservation.
    - i. The system explains that the reservation wasn't successful and that the student may try again.
    - ii. The use case ends with no pending reservation request.



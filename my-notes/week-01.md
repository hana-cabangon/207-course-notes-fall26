# Week 1 - Extra Notes & Gotchas

## 1.2.5.3 Declare a variable using a name that already exists
You can't have two identically named variables in the same method/block because then the compiler and the reader will 
get confused. To reassign a local variable, you just reassign the variable without stating its type:
```java
public static void main(String[] args) {
    int i = 15;
    i = 42;
}
```
However, two different methods can both have a local variable with the same name because each method has its own 
seperate call frame.

## 1.4.1 Class `String`
Most reference types do require `new` when you instantiate them however, Java gives `String` a literal shortcut where
you don't need to specify `new` because double-quoted text is a string literal that Java automatically turns into a
`String` object.
```java
String s1 = new String("Hello");
// OR
String s1 = "bye"; //Do this because it uses Java's string pool instead of allocating extra memory for a duplicate.
```
Know the differences here:
```java
String s1 = new String("Hello");
String s2 = new String("Hello");
System.out.println(s1 == s2); // false (two seperate objects)

String s1 = "Hello";
String s2 = "Hello"; //utilizes string pool for object reuse
System.out.println(s1 == s2); // true (same pooled reference)
```

## 1.5.1 Abstractions
Abstractions is simplifying something complex by keeping only the details that matter for your program and hiding the
rest. 2 ways abstractions are used in Java:
- **Data modelling (Classes):** Represent the concept using only the attributes and behaviors your program actually cares
about (e.g., class `Student` would care about `name` and `studentNumber`, not `height`, so hide it).
- **Implementation hiding (Interfaces/Abstract classes):** Expose what an object can do without forcing the caller to 
care/see how it works under the hood (e.g., using interfaces and then having the implementations in the classes).

## 1.5.2 APIs (*Application Programming Interface*)
The Java API docs act like a contract/rulebook telling you what a class can do, what inputs to pass in, and what you
get back—without forcing you to care how it's built under the hood.

## 1.6.5.1 Mixing types within an array is made possible by inheritance
- **NOTE!: Only reference types inherit from `Object`--primitives do NOT since they store actual values, they don't
    point to objects.**


- **Upcasting:** Because every class (and every array) inherits from `Object`, an `Object[]` can store different
reference types (such as `String`, `Monster`, or `new int[50]`). Upcasting doesn't use casting calls because it uses
inheritance logic!
```java
Object[] miscellany = new Object[5];
miscellany[0] = "Songbird";     // String is-a Object
miscellany[2] = new int[50];   // int[] is-a Object (not individual ints)
```
- **Downcasting:** Telling the compiler to treat a broader (supertype) reference expression as a more specific (subtype)
type, verified at runtime.
```java
Object[] miscellany = new Object[5];
String s = miscellany[0]; // Compile error: Object cannot be assigned to String without a cast.
// not every Object is-a String.

// SOLUTION: cast the specified index in the reference variable down to temporarily match the type we're assigning.
String s = (String) miscellany[0]; // use round brackets to state the type we want to cast to.
```

- **Dangerous Downcasting:**  
```java
Object[] miscellany = new Object[5];
miscellany[0] = new Monster("Fred"); // Actually a Monster, not a String
miscellany[2] = new int[50];         // Actually an int[], not a String

// Compiles fine because the compiler trusts your (String) cast,
// but throws ClassCastException at runtime because miscellany[0] is a Monster!
String s = (String) miscellany[0];
```

- **Safe Downcasting:** Using an if-block to first check the type before assigning it.
```java
if (miscellany[0] instanceof String) {
String s = (String) miscellany[0];
}
```

## 1.6.6. Two-dimensional arrays
```java
int[][] table;
table = new int[50][3]; // outer array length is 50, each array item is an array of length 3.
// NOTE! Creating a new array with `new` specifies length, not 0-based indices.

table[49][2] = 123; // Works because it's pointing to the 50th array item and its 2nd inner array item.

table[2][49] = 123; // Doesn't work because the inner array items are only of size 3, 49 exceeds.
```

## 1.6.6.1 Irregularly dimensioned arrays!
- **Adjusting the inner array lengths using a block**
```java
int[][] table;
table = new int[50][]; // inner array lengths not yet assigned

for (int i = 0; i < 50; i++) { // we can create the inner array lengths using a block
    table[i] = new int[3];
        }

// int i = 0; (Start) --> starts a counter at the first index of the 50-element outer array.
// i < 50; (Stopping condition) --> keep looping while i < 50 (0-49)
// i++; (Step) --> Adds 1 to i at the end of each pass so you move to the next outer slot.
// table[i] = new int[3]; (Action per pass) --> create an array of 3 at the corresponding index slot.
```

## 1.7.6 Shallow copy vs deep copy
- **Shallow copy:** Duplicates the outer container and copies the references inside, leaving inner objects shared
(aliased).
```java
int[][] table = {
    {11, 22},
    {5, 10}
};

// HARDCODING ARRAY DIMENSIONS
int[][] copy = new int[2][2];
for (int i = 0; i < table.length; i++) {
    copy[i] = table[i]; // copies a pointer to table's inner array object (aliasing)
}

// NO HARDCODING ARRAY DIMENSIONS
//int[][] copy = new int[table.length][];
//for (int i = 0; i < table.length; i++) {
//    copy[i] = table[i];
//}

int[] row = {0, 0};
copy[0] = row; // changes copy only
copy[1][1] = -99999; // changes table!!
```
- **Deep copy:** Duplicates the outer container AND recursively copies every inner object/array at every level so the
copy is completely independent.
```java
int[][] table = {
{11, 22},
{5, 10}
};

// HARDCODING ARRAY DIMENSIONS
int[][] copy = new int[2][2];
for (int i = 0; i < table.length; i++) {
    for (int j = 0; j < table[i].length; j++) {
        copy[i][j] = table[i][j];
        }
}

// NO HARDCODING ARRAY DIMENSIONS
//int[][] copy = new int[table.length][]; // creates outer array {{TBD},{TBD}} without establishing the inner arrays yet
//for (int i = 0; i < table.length; i++) {
//    copy[i] = new int[table[i].length]; // creates inner array {{_,_},{_,_}}
//    for (int j = 0; j < table[i].length; j++) {
//        copy[i][j] = table[i][j]; // copies the primitive types within table's inner array objects
//        }
//}

int[] row = {0, 0};
copy[0] = row; // changes copy only
copy[1][1] = -99999; // changes copy only
```

## 1.8.1 if Statements
**Java / Python:**
- `&&` = `and`
- `||` = `or`
- `!` = `not`


## 1.8.2.1. Enhanced for-loops
- **Enhanced for-loops:** Best use case is when you care about what each element is, not where it sits in the array (e.g., 
counting how many 'a' characters are in a char array, sum all prices in a lsit, or print every name).
```java
for (ElementType item: arrayorCollection) {
    // use item
}
```
- **Regular for-loops:** Best use case is when position matters (e.g., finding a certain index to replace or compare).
```java
for (initialization; termination; increment) {
    loop body
}
```

## 1.8.3.1. do-while Loops
- **do-while Loops:** checks its condition after the loop runs.
```java
do {
    // your code
} while (condition);
```

- **Regular while Loops:** checks its condition before the loop runs.
```java
while (condition) {
    // your code
}
```

## 1.9 Parameters
- **Parameters (in the method header):** define what slots and types are required by the method (e.g., int n, String 
s --> n and s).
- **Arguments (at the method call):** they supply the actual values placed into the slots when calling the method via
variables, literals, or expressions (e.g., Variable count --> count = 5, literal --> 13, expression --> "nonsense").

## 1.9.1.3. Compound object mixing mutable and immutable
- **When passing primitive types...** they hold the value directly
- **When passing reference types...** they reference an object
- **Mutable:** `StringBuilder`, Arrays (`int[]`, `String[]`, `boolean[]`, etc.), ArrayList
  
  - **Arrays** = fixed size once created
  - **ArrayList** = resizable
- **Immutable:** `String`, Wrapper objects (`Integer`, `Double`, `Boolean`, etc.), 
  
  - **Wrapper objects** = object in java that wraps a single primitive value inside a class so it's treated like an 
  object.
    - PRO: allows primitives to be used as objects which is useful if an Object input is needed.
    - CON: they use extra memory and speed overhead.

## GitHub & Token Creation Info
- **Token naming convention:** `<scope-or-repo>-<purpose>-<device-or-tool>`
  - Example: `207-course-notes-git-macbook`


- **Classic token = a master key to your entire apartment building.** Anyone holding it can enter every repository you
own, change settings, or even delete repos.
  - Best use case: when a specific feature isn't supported by fine-grained tokens, fallback is classic.


- **Fine-grained tokens = a keycard for just one room.** You pick the exact repository and the exact action (like just
pushing code), so it can't touch anything else.
  - Best use case: only need to push and pull code for a specific repo.


- **Expiration:** Think of a token like a password written on a sticky note. If you accidentally push it to a public
repo or someone gets access to an old laptop, a "No expiration" key works forever until you remember to cancel it.
Giving it an expiration date (like 90 days or 1 year) guarantees that even if you forget about it, the key automatically
self-destructs later so a stranger can't randomly stumble into your account years down the road.
  - Best practice: ALWAYS set an expiration!
  


- **Repository Permissions:** If just using GitHub for the basic version control functions, select `Contents` > dropdown
`Read and write`.
  - **Read and write:** You can both read the repo and modify its contents—meaning `git push`, adding/updating/deleting
  files, and creating or updating branches.
  - **Read-only:** You can download, view, and `git clone` or `git pull` files from the repo, but GitHub will reject any
  `git push`, file edits, or branch deletions with a 403 error.

## Compiling & Running Code in IntelliJ
- `pom.xml` stands for Project Object Model, and it is the XML configuration/build file Apache Maven uses to build, compile,
test, and package a Java project.
  - Right click the file > Add as Maven Project > allows you to now run your code

## Week 1 Exercise Notes
- **Exercise 1 (Odd-index sum):**
  - When implementing a local method, remember to declare the local variable with type and intialization.


- **Exercise 2 (First letters):**
  - If possible, use `StringBuiler` for less memory. If you must output `String`, use `.toString()` to convert it back.


- **Exercise 3 (Aliasing and side effects):** 
  - Creating a new array makes an empty array with default values: `int[] copy = new int[4];` produces `[0,0,0,0]`
  - Mutating the original array object: `arr[i] += amount`
  - Copying the original array object with the changes: `copy[i] = arr[i] + amount;`


- **Exercise 4 (Digital sum):**
  - Arrays use a field (`arr.length`, no parentheses), while String and other classes with a length() method need 
  parentheses (`s.length()`). 
  - **Non-static (instance) methods** are called on an object instance, whereas **static methods** are called on the
  class itself e.g., `Integer.toString(n)` 
    - **Autoboxing** converts a primitive into its wrapper object (`Integer obj = n;`).
    - **Unboxing** converts a wrapper object back into a primitive (`int x = obj;`). 
  - Primitives do not support indexing, and only arrays use [] syntax (`arr[i]`). Strings use `.charAt(i)` and lists 
  use `.get(i)`
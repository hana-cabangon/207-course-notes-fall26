# Week 4 - Extra Notes & Gotchas

## 4.1 Creating and showing a window in Java
Always type the following `SwingUtilities.invokeLater` before creating your visual components for security and threading reasons:
```java
public class MainFraime {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // whatever code you want executed
        });
    }    
}

```

## 4.2 Java Swing visual components
- `JFrame`: The whole window itself (the outer frame on your screen). 
- `JPanel`: An invisible container box used to group components together and control their layout (horizontal by
default, or vertical using `BoxLayout.Y_AXIS`). You can put JPanels inside other JPanels.
- `JLabel`: Read-only text (like "First Name:" or "Last Name:") used to label things.
- `JTextField`: A single-line text box where the user can type input.
  - input = int --> roughly how many characters fit horizontally in the input box.
- `JButton`: A clickable button (like "Submit" or "Cancel").

**Mental model for grouping the components:** Group based on what makes sense together on screen—NOT by component type
(don't put all labels in one panel and all text boxes in another).
- You're basically reading the screen row by row (top to bottom), and inside each row you're listing its components
left to right.
  - **Each small `JPanel` = one horizontal row** (items sitting side-by-side from **left to right**). 
  - **`mainPanel` = the vertical stack** holding those rows from **top to bottom**.

**STEPS**
1. Build each row panel (firstNamePanel, lastNamePanel, buttonPanel) going top-to-bottom across rows, and left-to-right when adding components into each row.

2. Build mainPanel with BoxLayout.Y_AXIS and .add(...) those row panels in top-to-bottom order.

3. Attach mainPanel to the JFrame (frame.setContentPane(mainPanel)), then call pack() and setVisible(true).

NOTE! `button` and `label` initialization can occur in the declaration portion or the constructor:
```java
public class CounterPanel extends JPanel {

  private int count = 0;
  private final JButton button;
  private final JLabel label;

  public CounterPanel() {
    this.label = new JLabel("Count: 0");
    this.button = new JButton("Click me");

    add(label);
    add(button);
  }
}


// OR


public class CounterPanel extends JPanel {

  private int count = 0;
  private final JButton button = new JButton("Click me");
  private final JLabel label = new JLabel("Count: 0");

  public CounterPanel() {
    add(button);
    add(label);
  }
}
```

## Week 4 Exercise Notes
**Typical flow:**
1. Create a JPanel subclass that initializes child components (buttons, labels, text fields), adds them to the panel
(with a layout), and wires `addActionListener(...)`.
2. In `main()`, use `SwingUtilities.invokeLater(...)` to create a `JFrame`, attach the `JPanel`
(e.g., `setContentPane(...)`), call `pack()`, and set it visible.


The `BoxLayout(_,_)` constructor takes two arguments:
- **#1 target (Container)** — The container (such as `mainPanel`) that this `BoxLayout` will manage. Because `BoxLayout` tracks
the components inside that specific container, you pass the panel reference here. 
- **#2 axis (int)** — The direction in which components are laid out, passed using one of `BoxLayout`'s axis constants:
  - `BoxLayout.Y_AXIS`: Vertical stacking (top to bottom). 
  - `BoxLayout.X_AXIS`: Horizontal row (left to right). 
  - `BoxLayout.PAGE_AXIS`: Vertical stacking following page flow direction. 
  - `BoxLayout.LINE_AXIS`: Horizontal placement following line direction.
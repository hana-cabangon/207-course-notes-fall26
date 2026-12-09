/**
 * Exercise (Chapter 1: Introduction to Java) — while loops and integer
 * arithmetic.
 *
 * Complete {@link #digitSum(int)} below using a while loop.
 *
 * Relevant reading: 1.8.3. while Loops (and 1.2. Variables and Types).
 */
public class DigitSum {

    public static void main(String[] args) {
        // Should print 15 (1 + 2 + 3 + 4 + 5) once digitSum is implemented.
        System.out.println("digitSum(12345) = " + digitSum(12345));
    }

    /**
     * Returns the sum of the decimal digits of {@code n}. Negative numbers are
     * treated by their absolute value, so {@code digitSum(-123) == 6}.
     *
     * @param n any int
     * @return the sum of its decimal digits
     */
    public static int digitSum(int n) {
        // TODO: complete
        // SOLUTION:
        int sum = 0;
        String s = Integer.toString(Math.abs(n)); // Autoboxing = turned primitive (int) into object (String)

        // NOTE! arrays use a field (arr.length, no parentheses), while String and other classes with a length()
        // method need parentheses (s.length()).
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i); // char = any single 16-bit Unicode character (letters, digits, symbols, etc.)
            sum += c - '0';
            // Rule of thumb: subtract '0' (with single quotes) whenever you have a char representing a decimal digit
            // ('0'–'9') and want its numeric int value (0–9).
        }
        return sum;
    }
}

// NOTE! For a non-static (instance) method, you need an object instance created first, and then you call the method on that object.
// ALSO indexing doesn't work on primitive types, only on arrays, classes, collections etc via methods like .charAt()

// Autoboxing = primitive into wrapper object (e.g., Integer obj = n;)
// Unboxing = wrapper object back into primitive (e.g., int x = obj;)

// In the above code, we could've seperated the autoboxing step but because the Integer.toString() method is static, we
// can just call it directly instead of making the object first like below...
//      Integer obj = n; --> Autoboxing
//      String s = Integer.toString(obj);
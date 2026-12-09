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


//        // SOLUTION 1: Autoboxing
//        int sum = 0;
//        Integer obj = Math.abs(n); // Autoboxing step (int -> Integer)
//        String s = Integer.toString(obj);
//
//        for (int i = 0; i < s.length(); i++) {
//            char c = s.charAt(i); // char c = s[i] is INCORRECT bc [] are used in arrays, must use .charAt() method.
//            sum += c - '0';
//        }
//        return sum;


        // SOLUTION 2: Static method call
        int sum = 0;
        String s = Integer.toString(Math.abs(n)); // Static method call

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i); // char = any single 16-bit Unicode character (letters, digits, symbols, etc.)
            sum += c - '0'; // must subtract '0' (with single quotes) whenever you have a char representing a decimal digit
        }
        return sum;
    }
}


// IMPORTANT NOTES
// - Arrays use a field (arr.length, no parentheses), while String and other classes with a length() method need parentheses (s.length()).
// - Non-static (instance) methods are called on an object instance, whereas static methods are called on the class itself (e.g., Integer.toString(n)).
// - Autoboxing converts a primitive into its wrapper object (e.g., Integer obj = n;), and unboxing converts a wrapper object back into a primitive (e.g., int x = obj;).
// - Primitives do not support indexing, and only arrays use [] syntax (arr[i]). Strings use .charAt(i) and lists use .get(i).

class oprat {
    public static void main(String[] args) {

        int a = 10;
        int b = 3;

        // =================================
        // 1. ARITHMETIC OPERATORS
        // =================================

        System.out.println("===== ARITHMETIC OPERATORS =====");

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));

        
        // =================================
        // 2. RELATIONAL OPERATORS
        // =================================

        System.out.println("\n===== RELATIONAL OPERATORS =====");

        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));


        // =================================
        // 3. LOGICAL OPERATORS
        // =================================

        System.out.println("\n===== LOGICAL OPERATORS =====");

        boolean x = true;
        boolean y = false;

        System.out.println("AND: " + (x && y));
        System.out.println("OR: " + (x || y));
        System.out.println("NOT: " + (!x));
   
 
        // =================================
        // 4. ASSIGNMENT OPERATORS
        // =================================

        System.out.println("\n===== ASSIGNMENT OPERATORS =====");

        int c = 10;

        System.out.println("Original c: " + c);

        c += 5;
        System.out.println("c += 5: " + c);

        c -= 3;
        System.out.println("c -= 3: " + c);

        c *= 2;
        System.out.println("c *= 2: " + c);

        c /= 4;
        System.out.println("c /= 4: " + c);

        c %= 3;
        System.out.println("c %= 3: " + c);


        // =================================
        // 5. UNARY OPERATORS
        // =================================

        System.out.println("\n===== UNARY OPERATORS =====");

        int d = 5;

        System.out.println("Original d: " + d);

        System.out.println("Pre-increment: " + (++d));
        System.out.println("Post-increment: " + (d++));
        System.out.println("After increment: " + d);

        System.out.println("Pre-decrement: " + (--d));
        System.out.println("Post-decrement: " + (d--));
        System.out.println("After decrement: " + d);

        System.out.println("Unary minus: " + (-d));
        System.out.println("Unary plus: " + (+d));


        // =================================
        // 6. BITWISE OPERATORS
        // =================================

        System.out.println("\n===== BITWISE OPERATORS =====");

        int p = 5;
        int q = 3;

        System.out.println("Bitwise AND: " + (p & q));
        System.out.println("Bitwise OR: " + (p | q));
        System.out.println("Bitwise XOR: " + (p ^ q));
        System.out.println("Bitwise NOT: " + (~p));


        // =================================
        // 7. SHIFT OPERATORS
        // =================================

        System.out.println("\n===== SHIFT OPERATORS =====");

        int n = 8;

        System.out.println("Left shift: " + (n << 1));
        System.out.println("Right shift: " + (n >> 1));
        System.out.println("Unsigned right shift: " + (n >>> 1));


        // =================================
        // 8. TERNARY OPERATOR
        // =================================

        System.out.println("\n===== TERNARY OPERATOR =====");

        int marks = 75;

        String result = (marks >= 35)
                        ? "PASS"
                        : "FAIL";

        System.out.println("Marks: " + marks);
        System.out.println("Result: " + result);


        // =================================
        // FINAL CALCULATION
        // =================================

        System.out.println("\n===== FINAL CALCULATION =====");

        int num1 = 20;
        int num2 = 10;

        int sum = num1 + num2;
        int difference = num1 - num2;
        int product = num1 * num2;

        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
        System.out.println("Product: " + product);
    }
}

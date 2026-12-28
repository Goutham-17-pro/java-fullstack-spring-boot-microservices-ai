
class AllOperators {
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

    }
}

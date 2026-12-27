class DataTypes {
    public static void main(String[] args) {

        // 1. Primitive Data Types

        byte a = 100;
        short b = 1000;
        int c = 50000;
        long d = 123456789L;

        float e = 10.5f;
        double f = 20.56789;

        char g = 'A';
        boolean h = true;

        // 2. Non-Primitive Data Types

        String name = "Goutham";

        int[] marks = {80, 85, 90};

        // Display Primitive Data Types

        System.out.println("----- Primitive Data Types -----");

        System.out.println("Byte: " + a);
        System.out.println("Short: " + b);
        System.out.println("Int: " + c);
        System.out.println("Long: " + d);
        System.out.println("Float: " + e);
        System.out.println("Double: " + f);
        System.out.println("Char: " + g);
        System.out.println("Boolean: " + h);

        // Display Non-Primitive Data Types

        System.out.println("\n----- Non-Primitive Data Types -----");

        System.out.println("String: " + name);

        System.out.println("Array Elements:");

        for (int i = 0; i < marks.length; i++) {
            System.out.println(marks[i]);
        }

        // Type Casting

        int x = 100;
        double y = x;

        System.out.println("\n----- Type Casting -----");
        System.out.println("Integer: " + x);
        System.out.println("Double: " + y);

        // Performance Example

        System.out.println("\n----- Calculation -----");

        int num1 = 10;
        int num2 = 20;

        int sum = num1 + num2;

        System.out.println("Sum: " + sum);
    }

    
}

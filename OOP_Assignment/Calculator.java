public class Calculator {

    // Method for addition
    int add(int a, int b) {
        return a + b;
    }

    // Method for subtraction
    int subtract(int a, int b) {
        return a - b;
    }

    // Method for multiplication
    int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        System.out.println("Addition: " + calc.add(10, 5));

        System.out.println("Subtraction: " + calc.subtract(10, 5));

        System.out.println("Multiplication: " + calc.multiply(10, 5));
    }
}
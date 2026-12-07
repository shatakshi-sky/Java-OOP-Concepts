class ABC {
    public static void main(String[] args) {

        int a = 10;
        int b = 0;
        int c;

        System.out.println("Exception Handling in Java");
        System.out.println("---------------------------");

        System.out.println("Value of A: " + a);
        System.out.println("Value of B: " + b);

        try {
            System.out.println("\nPerforming Arithmetic Operations...");

            c = a + b;
            System.out.println("Addition: " + c);

            c = a - b;
            System.out.println("Subtraction: " + c);

            c = a * b;
            System.out.println("Multiplication: " + c);

            c = a / b;
            System.out.println("Division: " + c);
        }

        catch (ArithmeticException e) {
            System.out.println("\nException Caught!");
            System.out.println("Error: " + e);
            System.out.println("Division by zero is not allowed.");
        }

        finally {
            System.out.println("\nProgram execution completed.");
            System.out.println("Thank you!");
        }
    }
}

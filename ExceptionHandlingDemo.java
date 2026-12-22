class ExceptionHandlingDemo {
    public static void main(String[] args) {

        try {
            int num1 = 20;
            int num2 = 0;

            int result = num1 / num2;

            System.out.println("Result: " + result);
        }

        catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        }

        finally {
            System.out.println("Finally block is executed.");
            System.out.println("Program execution completed.");
        }
    }
}

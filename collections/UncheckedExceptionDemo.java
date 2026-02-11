public class UncheckedExceptionDemo {
    public static void main(String[] args) {

        // Use of unchecked exception
        try {
            // Example of ArithmeticException
            // int x = 3 / 0;
            throw new ArithmeticException("Division by zero");
        }
        catch (ArithmeticException e) {
            e.printStackTrace();
        }
    }
}

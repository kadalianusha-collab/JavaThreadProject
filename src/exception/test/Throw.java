package exception.test;

public class Throw {
    public static void main(String[] args) {

        try {
            int age = 16;

            if (age < 18) {
                throw new ArithmeticException("Not eligible to vote");
            }

            System.out.println("Eligible");

        } catch (ArithmeticException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}


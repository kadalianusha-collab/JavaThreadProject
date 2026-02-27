package exception.test;

public class MultipleCatch {
    public static void main(String[] args) {

        try {
            int arr[] = new int[3];
            arr[5] = 10;
        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Error");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index error");
        }

        System.out.println("Program continues...");
    }
}


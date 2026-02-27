package Thread.txt;

public class ThreadLambda {
    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            System.out.println("Thread using Lambda");
        });

        t1.start();
    }
}
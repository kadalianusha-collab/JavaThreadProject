package Thread.txt;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Executor {
    public static void main(String[] args) {

        ExecutorService service = Executors.newFixedThreadPool(2);

        service.execute(() -> {
            System.out.println("Task executed by thread pool");
        });

        service.shutdown();
    }
}
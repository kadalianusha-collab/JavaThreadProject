package java8.txt;

import java.util.*;

public class PsThree {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1,2,3,4,5);

        numbers.parallelStream()
                .forEach(n -> {
                    System.out.println(
                            n + " - " + Thread.currentThread().getName());
                });
    }
}
//Thread.currentThread().getName() shows which thread is executing.
//You will see:
//main thread
//ForkJoinPool worker threads
//This proves multiple threads are working.
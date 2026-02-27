package java8.txt;

import java.util.*;

public class PsOne{
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        System.out.println("Normal Stream:");
        numbers.stream()
                .forEach(n -> System.out.println(n));

        System.out.println("Parallel Stream:");
        numbers.parallelStream()
                .forEach(n -> System.out.println(n));
    }
}
//stream() → Single thread
//parallelStream() → Multiple threads
//Parallel output order may change
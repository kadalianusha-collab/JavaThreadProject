package java8.txt;

import java.util.*;

public class PsTwo {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1,2,3,4,5);

        numbers.parallelStream()
                .forEachOrdered(System.out::println);
    }
}
//forEach() → Order not guaranteed
//forEachOrdered() → Order maintained
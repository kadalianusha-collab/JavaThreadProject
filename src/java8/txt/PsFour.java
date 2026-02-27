package java8.txt;

import java.util.*;

public class PsFour {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10,15,20,25,30,35);

        numbers.parallelStream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * 2)
                .forEachOrdered(System.out::println);
    }
}
package streamApi.txt;

import java.util.*;

public class PeekMapToInt {
    public static void main(String[] args) {

        List<Integer> salaries = Arrays.asList(40000, 60000, 75000);

        int total = salaries.stream()
                .peek(s -> System.out.println("Original: " + s))
                .mapToInt(s -> s + 5000)
                .sum();

        System.out.println("Total After Increment: " + total);
    }
}
package streamApi.txt;

import java.util.*;
import java.util.stream.Collectors;

public class SortedLimit {
    public static void main(String[] args) {

        List<Integer> salaries = Arrays.asList(40000, 75000, 60000, 50000);

        List<Integer> top2 = salaries.stream()
                .sorted((a, b) -> b - a)   // Intermediate
                .limit(2)                 // Intermediate
                .collect(Collectors.toList());  // Terminal

        System.out.println(top2);
    }
}
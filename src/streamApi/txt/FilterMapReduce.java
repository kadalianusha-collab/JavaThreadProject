package streamApi.txt;

import java.util.*;

public class FilterMapReduce {
    public static void main(String[] args) {

        List<Integer> salaries = Arrays.asList(40000, 60000, 75000);

        int total = salaries.stream()
                .filter(s -> s > 50000)   // Intermediate
                .map(s -> s)              // Intermediate
                .reduce(0, Integer::sum); // Terminal

        System.out.println("Total: " + total);
    }
}
package streamApi.txt;

import java.util.*;

public class Reduce {
    public static void main(String[] args) {

        List<Integer> salaries = Arrays.asList(40000, 60000, 75000);

        int total = salaries.stream()
                .reduce(0, Integer::sum);

        System.out.println("Total Salary: " + total);
    }
}
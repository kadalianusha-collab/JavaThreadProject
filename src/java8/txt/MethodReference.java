package java8.txt;

import java.util.*;

public class MethodReference {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Zara", "Anu", "Ravi", "Kiran");

        // Lambda
        names.sort((a, b) -> a.compareTo(b));
        System.out.println("Lambda Sort: " + names);

        // Method Reference
        names.sort(String::compareTo);
        System.out.println("Method Reference Sort: " + names);
    }
}
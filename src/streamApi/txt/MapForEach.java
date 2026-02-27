package streamApi.txt;

import java.util.*;

public class MapForEach {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("anu", "ram", "john");

        names.stream()
                .map(String::toUpperCase)   // Intermediate
                .forEach(System.out::println);  // Terminal
    }
}
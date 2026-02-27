package streamApi.txt;

import java.util.*;
import java.util.stream.Collectors;

public class Skip{
    public static void main(String[] args) {

        List<String> names = Arrays.asList("A", "B", "C", "D", "E", "F");

        List<String> page = names.stream()
                .skip(3)      // Skip first 3 elements
                .limit(2)     // Take next 2
                .collect(Collectors.toList());

        System.out.println("Page Data: " + page);
    }
}
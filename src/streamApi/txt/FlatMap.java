package streamApi.txt;

import java.util.*;
import java.util.stream.Collectors;

public class FlatMap {
    public static void main(String[] args) {

        List<List<String>> list = Arrays.asList(
                Arrays.asList("A","B"),
                Arrays.asList("C","D")
        );

        List<String> result = list.stream()
                .flatMap(l -> l.stream())
                .collect(Collectors.toList());   // ✅ collect

        System.out.println(result);
    }
}
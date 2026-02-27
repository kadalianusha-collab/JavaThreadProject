package streamApi.txt;

import java.util.*;

public class FilterFindFirst {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(11,13,14,18);

        Optional<Integer> firstEven = numbers.stream()
                .filter(n -> n % 2 == 0)
                .findFirst();

        firstEven.ifPresent(System.out::println);
    }
}

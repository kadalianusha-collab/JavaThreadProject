package streamApi.txt;

import java.util.*;

public class AnyMatch {
    public static void main(String[] args) {

        List<Integer> marks = Arrays.asList(50, 40, 30, 90);

        boolean failed = marks.stream()
                .anyMatch(m -> m < 35);

        System.out.println("Any student failed? " + failed);
    }
}

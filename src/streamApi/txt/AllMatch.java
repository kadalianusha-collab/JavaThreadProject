package streamApi.txt;

import java.util.*;

public class AllMatch {
    public static void main(String[] args) {

        List<Integer> marks = Arrays.asList(50, 40, 60, 90);

        boolean allPass = marks.stream()
                .allMatch(m -> m >= 35);

        System.out.println("All students passed? " + allPass);
    }
}
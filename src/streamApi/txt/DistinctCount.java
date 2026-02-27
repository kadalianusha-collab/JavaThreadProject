package streamApi.txt;

import java.util.*;

public class DistinctCount {
    public static void main(String[] args) {

        List<String> emails = Arrays.asList(
                "a@gmail.com",
                "b@gmail.com",
                "a@gmail.com"
        );

        long count = emails.stream()
                .distinct()   // Intermediate
                .count();     // Terminal

        System.out.println("Unique Emails: " + count);
    }
}

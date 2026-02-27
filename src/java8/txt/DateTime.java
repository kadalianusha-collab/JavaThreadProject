package java8.txt;

import java.time.*;
import java.time.format.DateTimeFormatter;

public class DateTime {

    public static void main(String[] args) {

        // LocalDate - Only Date
        LocalDate today = LocalDate.now();
        System.out.println("Current Date: " + today);

        LocalDate birthDate = LocalDate.of(2000, 5, 15);
        System.out.println("Birth Date: " + birthDate);

        // LocalTime - Only Time
        LocalTime currentTime = LocalTime.now();
        System.out.println("Current Time: " + currentTime);

        LocalTime meetingTime = LocalTime.of(10, 30);
        System.out.println("Meeting Time: " + meetingTime);

        // LocalDateTime - Date + Time
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Current Date & Time: " + now);

        // ZonedDateTime - With Timezone
        ZonedDateTime indiaTime =
                ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        System.out.println("India Time: " + indiaTime);

        //  Period - Difference Between Dates (Age Calculation)
        Period age = Period.between(birthDate, today);
        System.out.println("Age: " + age.getYears() + " Years");

        // Duration - Difference Between Times
        Duration duration =
                Duration.between(meetingTime, currentTime);
        System.out.println("Meeting Duration (Minutes): "
                + duration.toMinutes());

        // DateTimeFormatter - Formatting Date
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        String formattedDate = today.format(formatter);
        System.out.println("Formatted Date: " + formattedDate);
    }
}
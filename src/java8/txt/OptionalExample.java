package java8.txt;

import java.util.*;

class User {
    String username;
    String email;
    String password;

    User(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }

    public String toString() {
        return username + " | " + email;
    }
}

public class OptionalExample {

    // Method to find user by username
    public static Optional<User> findUser(List<User> users, String username) {
        return users.stream()
                .filter(u -> u.username.equals(username))
                .findFirst();
    }

    public static void main(String[] args) {

        List<User> users = Arrays.asList(
                new User("siri", "siri@gmail.com", "1234"),
                new User("ravi", "ravi@gmail.com", "abcd"),
                new User("kiran", null, "xyz")   // email is null
        );

        // Find user
        Optional<User> userOpt = findUser(users, "kiran");

        // ifPresent()
        userOpt.ifPresent(u ->
                System.out.println("User Found: " + u));

        // map() (get email safely)
        String email = userOpt
                .map(u -> u.email)
                .orElse("Email not available");

        System.out.println("Email: " + email);

        // filter() (check password)
        Optional<User> validUser =
                userOpt.filter(u -> u.password.equals("xyz"));

        System.out.println("Password Valid: "
                + validUser.isPresent());

        // flatMap() (avoid nested Optional)
        Optional<String> safeEmail =
                userOpt.flatMap(u ->
                        Optional.ofNullable(u.email));

        System.out.println("Safe Email: "
                + safeEmail.orElse("No Email"));

        // orElse()
        User defaultUser =
                findUser(users, "unknown")
                        .orElse(new User("guest",
                                "guest@gmail.com", "0000"));

        System.out.println("Default User: " + defaultUser);

        // orElseGet()
        User generatedUser =
                findUser(users, "admin")
                        .orElseGet(() ->
                                new User("generated",
                                        "gen@gmail.com", "1111"));

        System.out.println("Generated User: " + generatedUser);

        // orElseThrow()
        try {
            User mustExist =
                    findUser(users, "notfound")
                            .orElseThrow(() ->
                                    new RuntimeException("User not found"));
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}


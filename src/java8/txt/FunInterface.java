package java8.txt;

import java.util.*;
import java.util.function.*;

class Students {
    int id;
    String name;
    double salary;

    public Students(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + salary;
    }
}

// Custom Functional Interface
@FunctionalInterface
interface BonusCalculator {
    double calculate(double salary);
}

public class FunInterface {

    public static void main(String[] args) {

        // Creating Students List
        List<Students> list = Arrays.asList(
                new Students(1, "Siri", 50000),
                new Students(2, "Ravi", 40000),
                new Students(3, "Kiran", 60000),
                new Students(4, "Sneha", 45000)
        );

        // Consumer (Print students)
        System.out.println("----- All Students -----");
        Consumer<Students> print = student -> System.out.println(student);
        list.forEach(print);

        // Predicate (Filter salary > 45000)
        System.out.println("\n----- Salary > 45000 -----");
        Predicate<Students> highSalary = student -> student.salary > 45000;
        list.stream()
                .filter(highSalary)
                .forEach(System.out::println);

        // Function (Extract Names)
        System.out.println("\n----- Student Names -----");
        Function<Students, String> getName = student -> student.name;
        list.stream()
                .map(getName)
                .forEach(System.out::println);

        // Supplier (Generate Random Bonus %)
        Supplier<Double> randomBonus = () -> Math.random() * 10;
        System.out.println("\nRandom Bonus %: " + randomBonus.get());

        // Custom Functional Interface (Bonus Calculation)
        BonusCalculator bonusCalc = salary -> salary * 0.10;

        System.out.println("\n----- Bonus Calculation -----");
        list.forEach(student ->
                System.out.println(student.name + " Bonus: " +
                        bonusCalc.calculate(student.salary)));

        // Comparator (Sorting by Salary)
        System.out.println("\n----- Sorted by Salary -----");
        list.stream()
                .sorted((s1, s2) -> Double.compare(s1.salary, s2.salary))
                .forEach(System.out::println);

        // Runnable (Thread Example)
        System.out.println("\n----- Thread Example -----");
        Runnable task = () -> System.out.println("Thread Running...");
        new Thread(task).start();
    }
}

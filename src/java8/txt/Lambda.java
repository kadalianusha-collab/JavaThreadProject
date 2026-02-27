package java8.txt;

import java.util.*;
import javax.swing.*;

class Employee {
    int id;
    String name;
    double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return id + " | " + name + " | " + salary;
    }
}

public class Lambda{

    public static void main(String[] args) {

        // COLLECTIONS + LAMBDA
        List<Employee> list = new ArrayList<>();
        list.add(new Employee(1, "siri", 50000));
        list.add(new Employee(2, "Ravi", 40000));
        list.add(new Employee(3, "Kiran", 60000));
        list.add(new Employee(4, "Sneha", 45000));

        System.out.println("----- All Employees -----");
        list.forEach(emp -> System.out.println(emp));

        // SORTING USING LAMBDA
        System.out.println("\n----- Sorted by Salary -----");

        Collections.sort(list,
                (e1, e2) -> Double.compare(e1.salary, e2.salary));

        list.forEach(System.out::println);

        // STREAM API
        System.out.println("\n----- Salary > 45000 -----");

        list.stream()
                .filter(emp -> emp.salary > 45000)
                .map(emp -> emp.name)
                .forEach(System.out::println);

        // THREAD USING LAMBDA
        System.out.println("\n----- Thread Example -----");

        Runnable task = () -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Thread Running: " + i);
            }
        };

        Thread t = new Thread(task);
        t.start();

        // EVENT HANDLING USING LAMBDA (Swing Button)

        JFrame frame = new JFrame("Lambda Event Example");
        JButton button = new JButton("Click Me");

        button.addActionListener(e ->
                System.out.println("Button Clicked Using Lambda"));

        frame.add(button);
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}


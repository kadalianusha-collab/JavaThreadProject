package streamApi.txt;

import java.util.*;
import java.util.stream.Collectors;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
}

public class FilterCollect {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "sai", 40000),
                new Employee(2, "Ram", 60000),
                new Employee(3, "John", 75000)
        );

//        employees.stream().filter(e-> {
//            System.out.println("PRINT 1");
//            return false;
//        });
//
//        employees.stream().filter(e-> {
//            System.out.println("PRINT 2");
//            return false;
//        }).toList();



        List<Employee> result = employees.stream()
                .filter(emp -> emp.salary > 50000)   // Intermediate
                .collect(Collectors.toList());       // Terminal

        result.forEach(e -> System.out.println(e.name + " " + e.salary));
    }
}
package com.test;

class Person {
    private String name;

    public void setName(String name) {

        this.name = name;
    }

    public String getName() {

        return name;
    }
}
class Employee extends Person {
    private double salary;

    public void setSalary(double salary) {

        this.salary = salary;
    }

    public double getSalary() {

        return salary;
    }
}
public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.setName("Rahul");
        emp.setSalary(50000);
        System.out.println(emp.getName() + " earns " + emp.getSalary());
    }
}

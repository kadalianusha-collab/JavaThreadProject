package com.test;

// Parent class
class Vehicle {
    void fuel() {
        System.out.println("Vehicle needs fuel");
    }
}

// Child class
class Car extends Vehicle {
    void brand() {
        System.out.println("Car brand is Toyota");
    }
}

// Main class
public class Inheritance {
    public static void main(String[] args) {
        Car c = new Car();
        c.fuel();   // inherited from Vehicle
        c.brand();  // child method
    }
}

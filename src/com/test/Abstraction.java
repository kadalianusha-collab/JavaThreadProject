package com.test;

abstract class Shape {
    abstract void draw();

    void info() {
        System.out.println("This is a shape");
    }
}

class Circle extends Shape {
    void draw() {
        System.out.println("Drawing a Circle");
    }
}

public class Abstraction {
    public static void main(String[] args) {
        Shape s = new Circle(); // Parent reference, child object
        s.draw();
        s.info();
    }
}

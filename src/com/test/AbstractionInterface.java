package com.test;

interface Vehicle1 {
    void start();
}

class Bike implements Vehicle1 {
    public void start() {
        System.out.println("Bike starts");
    }
}

public class AbstractionInterface {
    public static void main(String[] args) {
        Vehicle1 v = new Bike();
        v.start();
    }
}


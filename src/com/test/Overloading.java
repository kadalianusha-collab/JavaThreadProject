package com.test;

class Parent {

    public Parent(){
        System.out.println("constructor");
    }
    void show(int a) {
        System.out.println("Value: " + a);
    }

    void show(int a, int b) {
        System.out.println("Values: " + a + ", " + b);
    }
}

public class Overloading{
    public static void main(String[] args) {
        Parent p = new Parent();
        p.show(5);
        p.show(5, 10);
    }
}

package string.java;

class Animal {}

class Dog extends Animal {}
class Cat extends Animal {}
public class InstanceOf{

    public static void main(String[] args) {

        Animal a = new Cat();

        if (a instanceof Dog) {
            System.out.println("Dog object");
        } else if (a instanceof Cat) {
            System.out.println("Cat object");
        } else {
            System.out.println("Unknown animal");
        }
    }
}


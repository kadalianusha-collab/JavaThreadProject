class Parent {
    void message() {
        System.out.println("Message from Parent");
    }
}
class Child extends Parent {
    void message() {
        System.out.println("Message from Child");
    }
}

public class Overriding{
    public static void main(String[] args) {
        Parent p = new Child();
        p.message();
    }
}

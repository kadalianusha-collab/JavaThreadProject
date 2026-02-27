package cons.java;

class Parent {
    public Parent() {
        System.out.println("Parent constructor");
    }

    public Parent(int id){
        System.out.println("id ::"+id);
    }

}

interface A {
    void a();
}

interface B {
    void b();
}

class Child extends Parent implements A, B {

    Child() {
        super(12);
        System.out.println("Child constructor");
    }

    public void a() {}
    public void b() {}

    public static void main(String[] args) {
        new Child();
    }
}


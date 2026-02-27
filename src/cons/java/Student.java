package cons.java;
class Student {

    int id;
    String name;
    int age;

    Student() {
        System.out.println("No-arg constructor called");
    }

    Student(int id) {
        this.id = id;
        System.out.println("Constructor with id called");
    }

    Student(int id, String name) {
        this.id = id;
        this.name = name;
        System.out.println("Constructor with id and name called");
    }

    Student(int id, String name, int age) {
        this(id, name);
        this.age = age;
        System.out.println("Constructor with id, name, and age called");
    }

    void display() {
        System.out.println(id + " " + name + " " + age);
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student(101);
        Student s3 = new Student(102, "Anusha");
        Student s4 = new Student(103, "Anusha", 21);
        Singleton singleton = Singleton.getInstance();

        s4.display();
    }
}



package wrapper.txt;
import java.util.*;

public class All{

    public static void main(String[] args) {

        int a = 10;
        Integer obj1 = a;
        System.out.println("Autoboxing: " + obj1);

        Integer obj2 = 20;
        int b = obj2;
        System.out.println("Unboxing: " + b);

        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println("ArrayList: " + list);

        String s = "100";
        int num = Integer.parseInt(s);
        System.out.println("String to int: " + num);

        String str = Integer.toString(50);
        System.out.println("int to String: " + str);

        System.out.println("Max int: " + Integer.MAX_VALUE);
        System.out.println("Min int: " + Integer.MIN_VALUE);
        System.out.println("Is digit: " + Character.isDigit('7'));
        System.out.println("Boolean value: " + Boolean.parseBoolean("true"));

        Integer x = 100;
        Integer y = 100;
        Integer m = 200;
        Integer n = 200;


        System.out.println("100 == 100: " + (x == y));
        System.out.println("200 == 200: " + (m==n));
        System.out.println("200 equals 200: " + m.equals(n));

        Student st = new Student("Anusha", 85);
        System.out.println("Student: " + st.name + " " + st.marks);
        String str1="sample";
        String str2 = new String("sample");

        char ch='c';
        String str3="test";
    }
}

class Student {
    String name;
    Integer marks;

    Student(String name, Integer marks) {
        this.name = name;
        this.marks = marks;
    }
}


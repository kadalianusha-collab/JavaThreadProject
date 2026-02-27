package cons.java;

class Book {
    String title;

    Book(String title) {
        this.title = title;
    }

    Book(Book b)
    {

        this.title = b.title;
    }

    public static void main(String[] args) {
        Book b1 = new Book("Java");
        Book b2 = new Book(b1);

        System.out.println(b2.title);
    }
}


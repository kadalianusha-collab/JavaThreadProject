package cons.java;

class Para {
    private int id;
    private String name;

    public Para(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {

        return id;
    }

    public String getName() {

        return name;
    }

    public void display() {

        System.out.println(id + " " + name);
    }

    public static void main(String[] args) {
        Para e = new Para(101, "Anusha");

        e.display();

        System.out.println(e.getId());
        System.out.println(e.getName());
    }
}

// Concepts Covered:
// Data Types, Access Modifiers, final keyword, Constructors

public class ConstructorDemo {

    private final int id;
    protected String name;

    public ConstructorDemo(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println(id + " " + name);
    }

    public static void main(String[] args) {
        new ConstructorDemo(1, "ISS").display();
    }
}

// Concepts Covered:
// Class, Object, Instance Variables (State), Methods (Behavior)

public class BasicClassDemo {

    int count;

    void increment() {
        count++;
    }

    public static void main(String[] args) {
        BasicClassDemo obj = new BasicClassDemo();
        obj.increment();
        System.out.println(obj.count);
    }
}

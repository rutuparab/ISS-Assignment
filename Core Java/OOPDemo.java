// Concepts Covered:
// Inheritance, Method Overriding, Polymorphism,
// Abstraction, Encapsulation, Interfaces

interface Role {
    String getRole();
}

abstract class Person {
    protected String name;
    Person(String name) {
        this.name = name;
    }
    abstract String details();
}

class Student extends Person implements Role {

    Student(String name) {
        super(name);
    }

    public String getRole() {
        return "Student";
    }

    String details() {
        return name + " is a " + getRole();
    }
}

public class OOPDemo {
    public static void main(String[] args) {
        Person p = new Student("Prasanna");
        System.out.println(p.details());
    }
}

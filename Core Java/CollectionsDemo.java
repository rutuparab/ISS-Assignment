// Concepts Covered:
// List, Set, Map, Streams, Comparator, Custom Objects

import java.util.*;

class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class CollectionsDemo {

    public static void main(String[] args) {

        List<Student> list = new ArrayList<>();
        list.add(new Student(2, "Riya"));
        list.add(new Student(1, "Aman"));

        list.sort(Comparator.comparingInt(s -> s.id));

        Map<Integer, Student> map = new HashMap<>();
        for (Student s : list)
            map.put(s.id, s);

        map.values().forEach(s ->
            System.out.println(s.id + " " + s.name)
        );
    }
}

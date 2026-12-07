package com.vol2.objectorientedsaga;

// Association
class Teacher {
    void teach() {
        System.out.println("Teacher teaches students");
    }
}

class Student {
    void learn() {
        System.out.println("Student learns lessons");
    }
}

// Aggregation
class Department {
    String name;

    Department(String name) {
        this.name = name;
    }
}

class College {
    Department department;

    College(Department department) {
        this.department = department;
    }

    void display() {
        System.out.println("College has " + department.name);
    }
}

// Composition
class Room {
    void display() {
        System.out.println("Room belongs to House");
    }
}

class House {
    private Room room;

    House() {
        room = new Room();
    }

    void display() {
        room.display();
        System.out.println("House created");
    }
}

// Main class
public class RelationshipsDemo {

    public static void main(String[] args) {

        // Association
        Teacher t = new Teacher();
        Student s = new Student();

        t.teach();
        s.learn();

        // Aggregation
        Department d = new Department("ECE");
        College c = new College(d);

        c.display();

        // Composition
        House h = new House();
        h.display();
    }
}
package com.pratik;


import java.util.ArrayList;
import java.util.List;

class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println(id + " | " + name + " | " + marks);
    }
}

public class StudentManagementSystem {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        students.add(new Student(1, "Rahul", 85.5));
        students.add(new Student(2, "Amit", 90.0));
        students.add(new Student(3, "Priya", 92.5));

        System.out.println("Student Records:");

        for (Student student : students) {
            student.display();
        }
    }
}

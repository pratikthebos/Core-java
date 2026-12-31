package com.pratik;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class Student {
    private final int id;
    private final String name;
    private final List<String> subjects;

    public Student(int id, String name, List<String> subjects) {
        this.id = id;
        this.name = name;
        this.subjects = new ArrayList<>(subjects);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<String> getSubjects() {
        return Collections.unmodifiableList(subjects);
    }
}

public class ImmutableClassExample {
    public static void main(String[] args) {
        Student student = new Student(
                101, "Rahul",
                List.of("Java", "Spring Boot", "SQL"));

        System.out.println(student.getId());
        System.out.println(student.getName());
        System.out.println(student.getSubjects());
    }
}

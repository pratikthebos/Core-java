package com.pratik;


import java.util.ArrayList;
import java.util.List;

class Patient {
    int id;
    String name;
    String disease;

    Patient(int id, String name, String disease) {
        this.id = id;
        this.name = name;
        this.disease = disease;
    }

    void display() {
        System.out.println(id + " | " + name + " | " + disease);
    }
}

public class HospitalManagementSystem {
    public static void main(String[] args) {
        List<Patient> patients = new ArrayList<>();

        patients.add(new Patient(101, "Rahul", "Fever"));
        patients.add(new Patient(102, "Amit", "Cold"));
        patients.add(new Patient(103, "Priya", "Headache"));

        System.out.println("Patient Records:");

        for (Patient p : patients) {
            p.display();
        }
    }
}

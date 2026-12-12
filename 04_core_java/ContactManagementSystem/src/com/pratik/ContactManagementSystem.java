package com.pratik;


import java.util.*;

public class ContactManagementSystem {
    public static void main(String[] args) {
        Map<String, String> contacts = new HashMap<>();

        contacts.put("Rahul", "9876543210");
        contacts.put("Amit", "9876543211");
        contacts.put("Priya", "9876543212");

        System.out.println("All Contacts:");

        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        String searchName = "Rahul";

        if (contacts.containsKey(searchName)) {
            System.out.println("Contact Found: " + contacts.get(searchName));
        } else {
            System.out.println("Contact Not Found");
        }
    }
}

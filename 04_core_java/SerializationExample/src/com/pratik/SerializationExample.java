package com.pratik;


import java.io.*;

class User implements Serializable {
    private static final long serialVersionUID = 1L;

    int id;
    String name;

    User(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class SerializationExample {
    public static void main(String[] args) {
        User user = new User(101, "Pratik");

        try {
            // Serialization
            ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream("user.ser")
            );

            out.writeObject(user);
            out.close();

            System.out.println("Object serialized successfully");

            // Deserialization
            ObjectInputStream in = new ObjectInputStream(
                new FileInputStream("user.ser")
            );

            User restored = (User) in.readObject();
            in.close();

            System.out.println("ID: " + restored.id);
            System.out.println("Name: " + restored.name);

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

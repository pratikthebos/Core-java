package com.pratik;


class DatabaseConnection {

    private DatabaseConnection() {
        System.out.println("Database Connection Created");
    }

    private static class Holder {
        private static final DatabaseConnection INSTANCE =
                new DatabaseConnection();
    }

    public static DatabaseConnection getInstance() {
        return Holder.INSTANCE;
    }

    public void connect() {
        System.out.println("Connected to Database");
    }
}

public class ThreadSafeSingleton {
    public static void main(String[] args) {
        DatabaseConnection db1 =
                DatabaseConnection.getInstance();

        DatabaseConnection db2 =
                DatabaseConnection.getInstance();

        db1.connect();

        System.out.println("Same Object: " + (db1 == db2));
    }
}

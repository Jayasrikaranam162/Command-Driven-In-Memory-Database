package com.inmemorydb;

import com.inmemorydb.db.InMemoryDatabase;

import java.util.Scanner;

public class Main {

    private static final String DB_FILE = "db.txt";

    public static void main(String[] args) {

        InMemoryDatabase db = new InMemoryDatabase();
        Scanner scanner = new Scanner(System.in);

        db.start();
        db.loadFromFile(DB_FILE);
        System.out.println("InMemoryDB started. Enter commands:");

        while (true) {
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) continue;

            String[] parts = input.split(" ");

            try {
                switch (parts[0].toUpperCase()) {

                    case "PUT" -> {
                        int key = Integer.parseInt(parts[1]);
                        String value = parts[2];

                        if (parts.length == 4) {
                            long ttl = Long.parseLong(parts[3]);
                            db.put(key, value, ttl);
                        } else {
                            db.put(key, value);
                        }
                    }

                    case "GET" -> {
                        int key = Integer.parseInt(parts[1]);
                        String result = db.get(key);
                        System.out.println(result);
                    }

                    case "DELETE" -> {
                        int key = Integer.parseInt(parts[1]);
                        db.delete(key);
                    }

                    case "STOP" -> {
                        db.saveToFile(DB_FILE);
                        db.stop();
                        System.out.println("Database stopped");
                    }

                    case "START" -> {
                        db.start();
                        db.loadFromFile(DB_FILE);
                        System.out.println("Database started");
                    }

                    case "EXIT" -> {
                        db.saveToFile(DB_FILE);
                        System.out.println("Shutting down...");
                        return;
                    }

                    default -> System.out.println("Invalid command");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}

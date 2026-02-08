package com.inmemorydb.db;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class InMemoryDatabase {

    private final Map<Integer, Entry> store = new HashMap<>();
    private boolean running = false;

    // ================= Lifecycle =================

    public synchronized void start() {
        running = true;
    }

    public synchronized void stop() {
        running = false;
    }

    public synchronized boolean isRunning() {
        return running;
    }

    // ================= CRUD =================

    public synchronized void put(Integer key, String value) {
        if (!running) return;
        store.put(key, new Entry(value, -1));
    }

    public synchronized void put(Integer key, String value, long ttlMillis) {
        if (!running) return;
        long expiry = System.currentTimeMillis() + ttlMillis;
        store.put(key, new Entry(value, expiry));
    }

    public synchronized String get(Integer key) {
        if (!running) return null;

        Entry entry = store.get(key);
        if (entry == null) return null;

        if (entry.isExpired()) {
            store.remove(key);
            return null;
        }
        return entry.value;
    }

    public synchronized void delete(Integer key) {
        if (!running) return;
        store.remove(key);
    }

    // ================= Persistence =================

    public synchronized void saveToFile(String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Map.Entry<Integer, Entry> e : store.entrySet()) {
                writer.write(e.getKey() + "|" + e.getValue().value + "|" + e.getValue().expiryTime);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving DB: " + e.getMessage());
        }
    }

    public synchronized void loadFromFile(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    Integer key = Integer.parseInt(parts[0]);
                    String value = parts[1];
                    long expiry = Long.parseLong(parts[2]);
                    store.put(key, new Entry(value, expiry));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading DB: " + e.getMessage());
        }
    }

    // ================= Inner Entry =================

    static class Entry {
        String value;
        long expiryTime;

        Entry(String value, long expiryTime) {
            this.value = value;
            this.expiryTime = expiryTime;
        }

        boolean isExpired() {
            return expiryTime != -1 && System.currentTimeMillis() > expiryTime;
        }
    }
}

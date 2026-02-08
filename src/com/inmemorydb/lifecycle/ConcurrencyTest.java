package com.inmemorydb.lifecycle;

import com.inmemorydb.db.InMemoryDatabase;

public class ConcurrencyTest {

    public static void main(String[] args) throws InterruptedException {

        // Key = Integer, Value = String
        InMemoryDatabase db = new InMemoryDatabase();
        db.start();

        Runnable writer = () -> {
            for (int i = 0; i < 1000; i++) {
                db.put(i, "Value-" + i);
            }
        };

        Runnable reader = () -> {
            for (int i = 0; i < 1000; i++) {
                db.get(i);
            }
        };

        Thread t1 = new Thread(writer);
        Thread t2 = new Thread(reader);
        Thread t3 = new Thread(writer);
        Thread t4 = new Thread(reader);

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();

        System.out.println("Concurrency test completed successfully");
    }
}

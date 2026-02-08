package com.inmemorydb.db;

public class Entry<V> {
    private final V value;
    private final long expiryTime; // -1 means no expiry

    public Entry(V value, long ttlMillis) {
        this.value = value;
        if (ttlMillis > 0) {
            this.expiryTime = System.currentTimeMillis() + ttlMillis;
        } else {
            this.expiryTime = -1;
        }
    }

    public V getValue() {
        return value;
    }

    public boolean isExpired() {
        return expiryTime != -1 && System.currentTimeMillis() > expiryTime;
    }
}

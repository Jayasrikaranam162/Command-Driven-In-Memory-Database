package com.inmemorydb.command;

public class Command {

    private final CommandType type;
    private final Integer key;
    private final String value;
    private final long ttl;

    public Command(CommandType type, Integer key, String value, long ttl) {
        this.type = type;
        this.key = key;
        this.value = value;
        this.ttl = ttl;
    }

    public CommandType getType() {
        return type;
    }

    public Integer getKey() {
        return key;
    }

    public String getValue() {
        return value;
    }

    public long getTtl() {
        return ttl;
    }
}

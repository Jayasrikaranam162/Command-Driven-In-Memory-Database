package com.inmemorydb.command;

public class CommandParser {

    public static Command parse(String input) {

        String[] parts = input.trim().split("\\s+");
        String cmd = parts[0].toUpperCase();

        switch (cmd) {

            case "PUT": {
                if (parts.length < 3) {
                    throw new IllegalArgumentException("PUT requires at least key and value");
                }

                Integer key = Integer.parseInt(parts[1]);
                String value = parts[2];

                long ttl = -1;
                if (parts.length == 4) {
                    ttl = Long.parseLong(parts[3]); // milliseconds
                }

                return new Command(CommandType.PUT, key, value, ttl);
            }

            case "GET": {
                Integer key = Integer.parseInt(parts[1]);
                return new Command(CommandType.GET, key, null, -1);
            }

            case "DELETE": {
                Integer key = Integer.parseInt(parts[1]);
                return new Command(CommandType.DELETE, key, null, -1);
            }

            case "START":
                return new Command(CommandType.START, null, null, -1);

            case "STOP":
                return new Command(CommandType.STOP, null, null, -1);

            case "EXIT":
                return new Command(CommandType.EXIT, null, null, -1);

            default:
                throw new IllegalArgumentException("Unknown command: " + cmd);
        }
    }
}

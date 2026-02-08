# InMemoryDB – Java In-Memory Key Value Store

## Overview
InMemoryDB is a lightweight, thread-safe, in-memory key-value database implemented in Java.
It supports basic CRUD operations, Time-To-Live (TTL) for keys, and persistence to disk.

This project is inspired by in-memory data stores like Redis and is built to understand
core backend concepts such as concurrency, data lifecycle, and persistence.

---

## Features
- Integer keys and String values
- Thread-safe operations using synchronized methods
- TTL (Time-To-Live) support for keys
- Automatic expiration of keys
- Persistence to file
- Command Line Interface (CLI)
- Start/Stop lifecycle support

---

## Project Structure
```
InMemoryDB
├── src
│   └── com
│       └── inmemorydb
│           ├── Main.java
│           ├── db
│           │   ├── InMemoryDatabase.java
│           │   └── Entry.java
│           ├── command
│           │   ├── Command.java
│           │   ├── CommandParser.java
│           │   └── CommandType.java
│           ├── exception
│           │   └── InvalidCommandException.java
│           └── lifecycle
│               └── DatabaseState.java
├── db.txt
└── README.md
```

---

## Data Model
Each key is associated with an Entry object that contains:
- value → stored String
- expiryTime
    - -1 indicates no expiration
    - otherwise stores epoch time in milliseconds

Expired keys are removed automatically during GET operations.

---

## Supported Commands

### PUT
```
PUT <key> <value>
PUT <key> <value> <ttl_in_milliseconds>
```

Example:
```
PUT 1 hello
PUT 2 world 3000
```

---

### GET
```
GET <key>
```

Returns:
- Stored value if key exists and is not expired
- null if key does not exist or is expired

---

### DELETE
```
DELETE <key>
```

Removes the key from the database.

---

### STOP
Stops the database and saves all data to disk.
```
STOP
```

---

### START
Starts the database and reloads persisted data from disk.
```
START
```

---

### EXIT
Safely shuts down the database and exits the application.
```
EXIT
```

---

## Persistence
- Data is persisted in a file named `db.txt`
- Automatically saved on STOP
- Automatically loaded on START
- File format:
```
key|value|expiryTime
```

Example:
```
1|hello|1707400000000
```

---

## How To Run (IntelliJ IDEA)
1. Open the project in IntelliJ IDEA
2. Navigate to `Main.java`
3. Click the ▶ Run button
4. Enter commands in the console

---

## Example Session
```
PUT 1 hello 3000
GET 1
hello
STOP
START
GET 1
hello
EXIT
```

---

## Thread Safety
All database operations are synchronized to ensure safe concurrent access
when accessed by multiple threads.

---

## Future Enhancements
- JUnit test suite
- Spring Boot REST API
- Background thread for automatic cleanup of expired keys
- Improved persistence and indexing

---

## Author
Developed as a Java backend learning project.

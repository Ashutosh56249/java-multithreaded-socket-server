# Java Socket Server: SingleThreaded, MultiThreaded and ThreadPool Implementation

## Author

**Ashutosh Patel**
Computer Science Engineering Student (2026 Batch)
Interested in Backend Development, System Design and Distributed Systems.

---

# Project Overview

This project demonstrates how to build **TCP socket servers in Java** using three different server architectures:

1. **Single Threaded Server**
2. **Multi Threaded Server**
3. **Thread Pool Based Server**

The goal of this project is to understand how backend servers handle multiple client connections and how concurrency improves performance and scalability.

This project is useful for learning **Java networking, multithreading, and server-side architecture**, which are fundamental concepts in backend development.

---

# Technologies Used

* Java
* TCP Socket Programming
* Multithreading
* ExecutorService (Thread Pool)
* Java Networking API

---

# Project Structure

```
SERVER
│
├── SingleThreaded
│   ├── Server.java
│   └── Client.java
│
├── MultiThreaded
│   ├── Server.java
│   └── Client.java
│
├── ThreadPool
│   ├── Server.java
│   └── Client.java
│
└── README.md
```

Each folder demonstrates a different approach to handling client connections.

---

# Server Implementations

## 1. Single Threaded Server

In this implementation, the server processes **one client at a time**.

Flow:

Client → Server → Response → Next Client

If multiple clients try to connect simultaneously, they must wait until the current request is completed.

This model is simple but **not scalable**.

---

## 2. Multi Threaded Server

In this implementation, the server creates a **new thread for every client connection**.

Flow:

Client 1 → Thread 1
Client 2 → Thread 2
Client 3 → Thread 3

This allows the server to handle **multiple clients simultaneously**.

However, if too many clients connect, it may create too many threads and consume large system resources.

---

## 3. Thread Pool Server

This implementation uses a **Thread Pool** with `ExecutorService`.

Instead of creating unlimited threads, the server maintains a fixed number of worker threads.

Example:

Thread Pool Size = 10

Client connections are assigned to available worker threads.

Flow:

Clients → Thread Pool → Worker Threads → Response

If all threads are busy, new client requests wait in a queue.

This is the **most scalable and production-friendly approach**.

---

# Example Code Snippet

Example of handling client connections using a thread pool:

```
ExecutorService threadPool = Executors.newFixedThreadPool(10);

while (true) {
    Socket clientSocket = serverSocket.accept();
    threadPool.execute(() -> handleClient(clientSocket));
}
```

This allows the server to process **multiple requests concurrently**.

---

# How To Run The Project

## Step 1: Compile the Code

Navigate to the respective folder and compile the files.

Example:

```
javac Server.java
javac Client.java
```

---

## Step 2: Run the Server

```
java Server
```

Example output:

```
Server is listening on port 8010
```

---

## Step 3: Run the Client

Open another terminal and run:

```
java Client
```

Example output:

```
Hello from server /127.0.0.1
```

Multiple client programs can be executed simultaneously to test concurrent connections.

---

# Learning Outcomes

This project helps in understanding:

* TCP client-server communication
* Java socket programming
* Multithreading concepts
* Thread management
* Thread pool architecture
* Concurrent request handling
* Backend server fundamentals

---

# Future Improvements

This project can be extended into a **mini web server** by adding:

* HTTP request parsing
* GET and POST request handling
* Request routing
* Logging system
* Performance monitoring
* Graceful server shutdown

---

# Why This Project Matters

Understanding how servers handle multiple client requests is an important skill for backend developers.

Concepts used in this project are similar to those used in:

* Web servers
* Backend APIs
* Microservices
* Distributed systems
* High-performance server architectures

---

# Contact

**Ashutosh Patel**
Computer Science Engineering Student
Focused on Backend Development and Scalable Systems.

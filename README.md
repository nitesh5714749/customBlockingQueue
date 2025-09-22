# CustomBlockingQueue

A simple Java implementation of a thread-safe, bounded blocking queue using `ReentrantLock` and `Condition` variables. This project demonstrates the producer-consumer pattern with custom synchronization logic.

## Features
- Thread-safe queue with configurable capacity
- Blocks producers when the queue is full
- Blocks consumers when the queue is empty
- Example usage with producer and consumer threads

## How It Works
- **CustomBlockingQueue**: Implements a generic blocking queue using a `LinkedList` for storage and Java concurrency primitives for synchronization.
- **Main**: Demonstrates usage by starting a producer and a consumer thread, each operating on the queue.

## Usage

### Prerequisites
- Java 8 or higher
- Maven (for building, optional)

### Running the Example
1. Clone or download this repository.
2. Compile the code:
   ```sh
   javac -d target/classes src/main/java/org/example/Main.java
   ```
3. Run the program:
   ```sh
   java -cp target/classes org.example.Main
   ```

You should see output showing the producer and consumer threads interacting with the queue, including waiting when the queue is full or empty.

## Project Structure
```
CustomQueue/
├── pom.xml
├── src/
│   └── main/
│       └── java/
│           └── org/
│               └── example/
│                   └── Main.java
└── target/
```

## CustomBlockingQueue API
- `put(T item)`: Adds an item to the queue, blocks if the queue is full.
- `take()`: Removes and returns an item from the queue, blocks if the queue is empty.
- `size()`: Returns the current number of items in the queue.

## License
This project is licensed under the MIT License.


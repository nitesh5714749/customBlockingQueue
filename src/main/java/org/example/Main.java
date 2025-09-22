package org.example;

import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class CustomBlockingQueue<T> {
    private final LinkedList<T> queue = new LinkedList<>();
    private final int capacity;

    private final Lock lock = new ReentrantLock();
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    public CustomBlockingQueue(int capacity) {
        this.capacity = capacity;
    }

    // Add an element to the queue, block if full
    public void put(T item) throws InterruptedException {
        lock.lock();
        try {
            while (queue.size() == capacity) {
                System.out.println("Queue full. Producer waiting...");
                notFull.await(); // Wait until space is available
            }
            queue.addLast(item);
            System.out.println("Produced: " + item);
            notEmpty.signal(); // Notify one consumer
        } finally {
            lock.unlock();
        }
    }

    // Remove an element from the queue, block if empty
    public T take() throws InterruptedException {
        lock.lock();
        try {
            while (queue.isEmpty()) {
                System.out.println("Queue empty. Consumer waiting...");
                notEmpty.await(); // Wait until an item is available
            }
            T item = queue.removeFirst();
            System.out.println("Consumed: " + item);
            notFull.signal(); // Notify one producer
            return item;
        } finally {
            lock.unlock();
        }
    }

    public int size() {
        lock.lock();
        try {
            return queue.size();
        } finally {
            lock.unlock();
        }
    }
}

// Example usage
public class Main {
    public static void main(String[] args) {
        CustomBlockingQueue<String> queue = new CustomBlockingQueue<>(3);

        // Producer thread
        Thread producer = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                try {
                    queue.put("Item-" + i);
                    Thread.sleep((int)(Math.random() * 1000));
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        // Consumer thread
        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                try {
                    String item = queue.take();
                    Thread.sleep((int)(Math.random() * 1500));
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        producer.start();
        consumer.start();
    }
}
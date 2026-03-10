package model;

import java.util.ArrayDeque;
import java.util.Queue;

public class EventQueue {
    private final Queue<Event> queue = new ArrayDeque<>();

    public synchronized void put(Event event) {
        queue.add(event);
        notifyAll();
    }

    public synchronized Event take() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }
        return queue.remove();
    }
}
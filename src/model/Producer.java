package model;

import java.util.Random;

public class Producer implements Runnable {
    private final EventQueue queue;
    private final int producerId;
    private final Random random = new Random();
    private volatile boolean running = true;

    private final String[] eventTypes = {"TEMPERATURE", "PING", "CHAT"};

    public Producer(EventQueue queue, int producerId) {
        this.queue = queue;
        this.producerId = producerId;
    }

    @Override
    public void run() {
        try {
            while (running && !Thread.currentThread().isInterrupted()) {
                Event event = generateRandomEvent();
                queue.put(event);

                System.out.println("Producer " + producerId + " produced: " + event);

                Thread.sleep(100 + random.nextInt(400));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Producer " + producerId + " stopped.");
    }

    public void stop() {
        running = false;
    }

    private Event generateRandomEvent() {
        String type = eventTypes[random.nextInt(eventTypes.length)];

        return switch (type) {
            case "TEMPERATURE" -> new Event(type, random.nextInt(35) + " C", producerId);
            case "PING" -> new Event(type, random.nextInt(200) + " ms", producerId);
            case "CHAT" -> new Event(type, "Hello from sensor " + producerId, producerId);
            default -> new Event("UNKNOWN", "???", producerId);
        };
    }
}
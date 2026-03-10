package model;

public class Consumer implements Runnable {
    private final EventQueue queue;
    private volatile boolean running = true;

    private int processedCount = 0;
    private int temperatureCount = 0;
    private int pingCount = 0;
    private int chatCount = 0;

    public Consumer(EventQueue queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        try {
            while (running && !Thread.currentThread().isInterrupted()) {
                Event event = queue.take();
                process(event);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Consumer stopped.");
        printStatistics();
    }

    public void stop() {
        running = false;
    }

    private void process(Event event) {
        processedCount++;

        switch (event.getSensorType()) {
            case "TEMPERATURE" -> temperatureCount++;
            case "PING" -> pingCount++;
            case "CHAT" -> chatCount++;
        }

        System.out.println("Consumer processed: " + event);
    }

    private void printStatistics() {
        System.out.println("\n=== Statistik ===");
        System.out.println("Total processed: " + processedCount);
        System.out.println("Temperature events: " + temperatureCount);
        System.out.println("Ping events: " + pingCount);
        System.out.println("Chat events: " + chatCount);
    }
}
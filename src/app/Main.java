package app;

import model.Consumer;
import model.EventQueue;
import model.Producer;

public class Main {
    public static void main(String[] args) {
        EventQueue queue = new EventQueue();

        Producer producer1 = new Producer(queue, 1);
        Producer producer2 = new Producer(queue, 2);
        Producer producer3 = new Producer(queue, 3);
        Consumer consumer = new Consumer(queue);

        Thread p1 = new Thread(producer1, "Producer-1");
        Thread p2 = new Thread(producer2, "Producer-2");
        Thread p3 = new Thread(producer3, "Producer-3");
        Thread c1 = new Thread(consumer, "Consumer-1");

        p1.start();
        p2.start();
        p3.start();
        c1.start();

        try {
            Thread.sleep(10_000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        producer1.stop();
        producer2.stop();
        producer3.stop();
        consumer.stop();

        p1.interrupt();
        p2.interrupt();
        p3.interrupt();
        c1.interrupt();

        try {
            p1.join();
            p2.join();
            p3.join();
            c1.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Program finished.");
    }
}
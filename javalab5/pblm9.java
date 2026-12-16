class Buffer {
    int value;
    boolean available = false;

    synchronized void produce(int num) {
        try {
            while (available) {
                wait();
            }

            value = num;
            System.out.println("Produced: " + value);

            available = true;
            notify();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    synchronized int consume() {
        try {
            while (!available) {
                wait();
            }

            int num = value;
            System.out.println("Consumed: " + num);

            available = false;
            notify();

            return num;

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return -1;
        }
    }
}

class Producer extends Thread {
    Buffer buffer;

    Producer(Buffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            buffer.produce(i);
        }
    }
}

class Consumer extends Thread {
    Buffer buffer;

    Consumer(Buffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            buffer.consume();
        }
    }
}

public class pblm9 {
    public static void main(String[] args) {

        Buffer buffer = new Buffer();

        Producer p = new Producer(buffer);
        Consumer c = new Consumer(buffer);

        p.start();
        c.start();
    }
}
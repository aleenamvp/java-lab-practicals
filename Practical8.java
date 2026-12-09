class Buffer {
    int data;
    boolean full = false;

    synchronized void put(int x) throws InterruptedException {
        while (full) wait();
        data = x;
        full = true;
        System.out.println("Produced: " + x);
        notify();
    }

    synchronized void take() throws InterruptedException {
        while (!full) wait();
        System.out.println("Consumed: " + data);
        full = false;
        notify();
    }
}

// Thread class
class Producer extends Thread {
    Buffer b;

    Producer(Buffer b) {
        this.b = b;
    }

    public void run() {
        try {
            for (int i = 1; i <= 3; i++)
                b.put(i * 10);
        } catch (InterruptedException e) { }
    }
}

// Runnable interface
class Consumer implements Runnable {
    Buffer b;

    Consumer(Buffer b) {
        this.b = b;
    }

    public void run() {
        try {
            for (int i = 1; i <= 3; i++)
                b.take();
        } catch (InterruptedException e) { }
    }
}

public class Practical8 {
    public static void main(String[] args) throws InterruptedException {
        Buffer b = new Buffer();

        Thread p = new Producer(b);
        Thread c = new Thread(new Consumer(b));

        p.start();
        c.start();

        p.join();
        c.join();

        System.out.println("Finished");
    }
}
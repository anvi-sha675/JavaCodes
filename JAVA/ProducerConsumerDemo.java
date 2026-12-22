class SharedBuffer {
    private int data;
    private boolean hasValue = false;

    // Producer puts value into buffer
    public synchronized void produce(int value) throws InterruptedException {
        while (hasValue) {
            wait(); // Wait until value is consumed
        }
        data = value;
        hasValue = true;
        System.out.println("Produced: " + value);
        notify(); // Notify consumer
    }

    // Consumer takes value from buffer
    public synchronized int consume() throws InterruptedException {
        while (!hasValue) {
            wait(); // Wait until value is produced
        }
        System.out.println("Consumed: " + data);
        hasValue = false;
        notify(); // Notify producer
        return data;
    }
}

class Producer extends Thread {
    private SharedBuffer buffer;

    public Producer(SharedBuffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        int value = 1;
        while (true) {
            try {
                buffer.produce(value++);
                Thread.sleep(1000); // Simulate production delay
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class Consumer extends Thread {
    private SharedBuffer buffer;

    public Consumer(SharedBuffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        while (true) {
            try {
                buffer.consume();
                Thread.sleep(1000); // Simulate consumption delay
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class ProducerConsumerDemo {
    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        SharedBuffer buffer = new SharedBuffer();
        Producer producer = new Producer(buffer);
        Consumer consumer = new Consumer(buffer);

        producer.start();
        consumer.start();
    }
}

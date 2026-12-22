class MyThread extends Thread {
    private String threadName;
    private int counter = 0;

    MyThread(String name) {
        threadName = name;
        setName(name);
    }

    @Override
    public void run() {
        try {
            while (true) {
                counter++;
                System.out.println(threadName + " executed " + counter + " time(s).");
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println(threadName + " interrupted.");
        }
    }
}

public class MultiThreads {
    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        MyThread csThread = new MyThread("CSthread");
        MyThread itThread = new MyThread("ITthread");

        csThread.start();
        itThread.start();
    }
}

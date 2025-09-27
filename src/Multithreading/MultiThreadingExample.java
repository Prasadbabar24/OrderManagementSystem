package Multithreading;

class MyThread1 extends Thread {
    private String threadName;
    MyThread1(String name) {
        threadName = name;
    }
    // Override the run method to define the task for the thread
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(threadName + " - Count: " + i);
            try {
                // Sleep for a while to simulate some work
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(threadName + " interrupted.");
            }
        }
        System.out.println(threadName + " finished.");
    }
}
public class MultiThreadingExample {
    public static void main(String[] args) {
        // Create instances of MyThread
        MyThread1 thread1 = new MyThread1("Thread 1");
        MyThread1 thread2 = new MyThread1("Thread 2");
        MyThread1 thread3 = new MyThread1("Thread 3");
        // Start the threads
        thread1.start();
        thread2.start();
        thread3.start();
        // Wait for all threads to finish
        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }
        System.out.println("All threads have finished.");
    }
}

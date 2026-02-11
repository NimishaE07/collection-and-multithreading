class MyThread extends Thread {

    // Thread task
    public void run() {
        System.out.println("Thread is running...");
    }
}

public class ThreadExample {
    public static void main(String[] args) {

        MyThread t1 = new MyThread();

        // Always use start() to begin a thread
        t1.start();
    }
}

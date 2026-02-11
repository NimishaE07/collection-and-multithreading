class NumberThread extends Thread {

    // Thread task
    public void run() {
        for (int i = 1; i <= 500; i++) {
            System.out.println(i);
        }
    }

    public static void main(String[] args) {

        NumberThread t1 = new NumberThread();
        NumberThread t2 = new NumberThread();

        // Start both threads
        t1.start();
        t2.start();
    }
}

public class MultiThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Multi-threaded execution:");
        long start = System.nanoTime();
        NumberPrinter printer1 = new NumberPrinter("Thread-1", 5);
        NumberPrinter printer2 = new NumberPrinter("Thread-2", 5);
        Thread thread1 = new Thread(printer1);
        Thread thread2 = new Thread(printer2);
        thread1.start(); // Start the first thread
        thread2.start(); // Start the second thread
        thread1.join(); // Wait for the first thread to finish
        thread2.join(); // Wait for the second thread to finish
        System.out.println("Time taken: " + (System.nanoTime() - start) / 1000000 + " ms");
    }
}

public class SingleThreadDemo {
    public static void main(String[] args) {
        System.out.println("Single-threaded execution:");
        long start = System.nanoTime();
        // The same work as MultiThreadDemo, one task after the other on the main thread
        new NumberPrinter("Task-1", 5).run();
        new NumberPrinter("Task-2", 5).run();
        System.out.println("Time taken: " + (System.nanoTime() - start) / 1000000 + " ms");
    }
}

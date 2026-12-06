class Counter {
    int value = 0;

    synchronized void increment() {
        value++;
    }
}

public class step {
    public static void main(String[] args) throws Exception {

        Counter counter = new Counter();

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        };

        Thread[] threads = new Thread[5];

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(task);
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("Final Counter: " + counter.value);
    }
}
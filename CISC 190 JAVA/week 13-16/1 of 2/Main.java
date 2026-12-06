public class Main {
    public static void main(String[] args) throws Exception {

        Runnable task = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println(Thread.currentThread().getName() + " : " + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {}
            }
        };

        Thread a = new Thread(task, "Thread-A");
        Thread b = new Thread(task, "Thread-B");
        Thread c = new Thread(task, "Thread-C");

        long start = System.currentTimeMillis();

        a.start();
        b.start();
        c.start();

        a.join();
        b.join();
        c.join();

        System.out.println("Total time: " + (System.currentTimeMillis() - start) + " ms");
    }
}
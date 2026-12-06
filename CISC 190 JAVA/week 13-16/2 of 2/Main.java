import java.util.concurrent.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        List<Callable<String>> tasks = List.of(
                () -> { Thread.sleep(3000); return "Database query done"; },
                () -> { Thread.sleep(1000); return "Cache lookup done"; },
                () -> { Thread.sleep(2000); return "API call done"; }
        );

        long start = System.currentTimeMillis();

        // 1) First result wins: like checking the cache first
        String first = executor.invokeAny(tasks);
        System.out.println("First response: " + first);

        // 2) Wait for everything: like building a page that needs all data
        List<Future<String>> all = executor.invokeAll(tasks);
        for (Future<String> f : all) {
            System.out.println("Got: " + f.get());
        }

        // 3) Handle each as it finishes
        CompletionService<String> service = new ExecutorCompletionService<>(executor);
        for (Callable<String> t : tasks) {
            service.submit(t);
        }
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println("Completed: " + service.take().get());
        }

        System.out.println("Total time: " + (System.currentTimeMillis() - start) + " ms");
        executor.shutdown();
    }
}
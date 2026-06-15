import java.util.concurrent.*;

class Task implements Callable<Integer> {

    private int number;

    public Task(int number) {
        this.number = number;
    }

    @Override
    public Integer call() {
        int result = number * number; // simple logic: square
        System.out.println("Processing: " + number + " by " + Thread.currentThread().getName());
        return result;
    }
}

public class ExecutorCallableDemo {

    public static void main(String[] args) {

        // 1. Create thread pool
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // 2. Submit tasks
        Future<Integer> f1 = executor.submit(new Task(2));
        Future<Integer> f2 = executor.submit(new Task(4));
        Future<Integer> f3 = executor.submit(new Task(6));
        Future<Integer> f4 = executor.submit(new Task(8));
        Future<Integer> f5 = executor.submit(new Task(10));

        try {
            // 3. Get results
            System.out.println("Result 1: " + f1.get());
            System.out.println("Result 2: " + f2.get());
            System.out.println("Result 3: " + f3.get());
            System.out.println("Result 4: " + f4.get());
            System.out.println("Result 5: " + f5.get());

        } catch (Exception e) {
            e.printStackTrace();
        }

        // 4. Shutdown executor
        executor.shutdown();
    }
}
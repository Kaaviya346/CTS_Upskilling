public class VirtualThreadDemo {

    public static void main(String[] args) {

        long start = System.currentTimeMillis();

        int count = 100_000;

        for (int i = 0; i < count; i++) {
            Thread.startVirtualThread(() -> {
                System.out.println("Virtual Thread: " + Thread.currentThread());
            });
        }

        long end = System.currentTimeMillis();

        System.out.println("Time taken (Virtual Threads): " + (end - start) + " ms");
    }
}
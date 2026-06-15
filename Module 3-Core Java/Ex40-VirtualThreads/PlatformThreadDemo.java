public class PlatformThreadDemo {

    public static void main(String[] args) {

        long start = System.currentTimeMillis();

        int count = 1000;

        for (int i = 0; i < count; i++) {
            Thread t = new Thread(() -> {
                System.out.println("Platform Thread: " + Thread.currentThread());
            });
            t.start();
        }

        long end = System.currentTimeMillis();

        System.out.println("Time taken (Platform Threads): " + (end - start) + " ms");
    }
}
package singleton;

public class ThreadSafeSingletonDemo {
    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> {
            ThreadSafeConfiguration cfg = ThreadSafeConfiguration.getInstance();
            System.out.println(Thread.currentThread().getName() +
                    " got instance with applicationName=" + cfg.getApplicationName());
        };

        // simulate multiple threads racing
        Thread t1 = new Thread(task, "T1");
        Thread t2 = new Thread(task, "T2");
        Thread t3 = new Thread(task, "T3");

        t1.start(); t2.start(); t3.start();
        t1.join(); t2.join(); t3.join();
    }
}

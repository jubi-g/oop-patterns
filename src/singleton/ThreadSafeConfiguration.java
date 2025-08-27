package singleton;

/**
 * Lazy-initialized Singleton with double-checked locking.
 * Ensures only one instance is created, even under heavy multi-threading.
 */
public class ThreadSafeConfiguration {
    // volatile prevents instruction reordering issues
    private static volatile ThreadSafeConfiguration instance;

    // private constructor
    private ThreadSafeConfiguration() {
        System.out.println("ThreadSafeConfig initialized.");
    }

    public static ThreadSafeConfiguration getInstance() {
        if (instance == null) {  // first check (no lock, fast path)
            synchronized (ThreadSafeConfiguration.class) {
                if (instance == null) {  // second check (with lock)
                    instance = new ThreadSafeConfiguration();
                }
            }
        }
        return instance;
    }

    // sample configuration properties for demo purposes
    private String applicationName = "MySingletonApp";
    public String getApplicationName() {
        return applicationName;
    }
    public void setApplicationName(String applicationName) {
        this.applicationName = applicationName;
    }
}

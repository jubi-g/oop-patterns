package singleton;

public class Configuration {
    private static final Configuration SINGLE_INSTANCE = new Configuration();

    // private constructor prevents `new Config()`
    private Configuration() {
        System.out.println("Config initialized.");
    }

    // global access point
    public static Configuration getInstance() {
        return SINGLE_INSTANCE;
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

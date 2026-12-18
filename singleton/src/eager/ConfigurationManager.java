package eager;

public class ConfigurationManager {
    public static ConfigurationManager INSTANCE = new ConfigurationManager();

    private ConfigurationManager(){}

    private final String databaseUrl = "localhost:3306";
    private volatile int timeout = 5000;

    public static ConfigurationManager getINSTANCE(){
         return INSTANCE;
    }

    public String getDatabaseUrl() {
        return databaseUrl;
    }

    public int getTimeout() {
        return timeout;
    }

    public void setTimeout(int timeout) {
        this.timeout = timeout;
    }

}

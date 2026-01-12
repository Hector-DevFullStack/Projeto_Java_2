public class SingletonConfig {
    private static SingletonConfig instance;
    private String systemName = "Sistema de Compras";

    private SingletonConfig() {}

    public static SingletonConfig getInstance() {
        if (instance == null) {
            instance = new SingletonConfig();
        }
        return instance;
    }

    public String getSystemName() {
        return systemName;
    }
}

package framework.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties PROPERTIES = new Properties();

    static {
        String env = System.getProperty("env", "qa");
        String path = "src/main/resources/environments/" + env + ".properties";
        try (FileInputStream fis = new FileInputStream(path)) {
            PROPERTIES.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load environment config: " + path, e);
        }
    }

    private ConfigReader() {}

    public static String getProperty(String key) {
        return PROPERTIES.getProperty(key);
    }
}

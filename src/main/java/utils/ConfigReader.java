
package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    public static void loadProperties() {

        properties = new Properties();

        try {
            FileInputStream file = new FileInputStream(
                    "src/main/resources/config.properties");

            properties.load(file);
            file.close();

        } catch (IOException e) {
            throw new RuntimeException(
                    "Unable to load config.properties", e);
        }
    }

    public static String getProperty(String key) {

        if (properties == null) {
            loadProperties();
        }

        return properties.getProperty(key);
    }
}

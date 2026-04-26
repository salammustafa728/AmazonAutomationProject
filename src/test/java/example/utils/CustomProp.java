package example.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class CustomProp {
    // We make the properties object static so it's loaded once
    private static Properties properties;

    // A private method to load the file only if it's not already loaded
    private static void loadProperties() {
        if (properties == null) {
            properties = new Properties();
            String path = System.getProperty("user.dir") + File.separator + "src" + File.separator + "main"
                    + File.separator + "resources" + File.separator + "config.properties";

            try {
                FileInputStream fileInputStream = new FileInputStream(path);
                properties.load(fileInputStream);
            } catch (IOException e) {
                throw new RuntimeException("Property file not found at: " + path);
            }
        }
    }

    public static String getProp(String key) {
        loadProperties(); // Ensure the file is loaded
        return properties.getProperty(key);
    }

}

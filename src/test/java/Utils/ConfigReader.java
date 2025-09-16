package Utils;

import io.github.cdimascio.dotenv.Dotenv;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties = new Properties();
    private static Dotenv dotenv;

    static {

        try {
            FileInputStream file = new FileInputStream("src/test/resources/config.properties");
            properties.load(file);
        } catch (IOException e) {
            e.printStackTrace();
        }


        dotenv = Dotenv.configure()
                .ignoreIfMissing()
                .load();
    }


    public static String get(String key) {

        String value = dotenv.get(key);
        if (value != null && !value.isEmpty()) {
            return value;
        }

        return properties.getProperty(key);
    }
}

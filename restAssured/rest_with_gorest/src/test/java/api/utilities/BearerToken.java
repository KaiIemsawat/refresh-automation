package api.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class BearerToken {
    private static String token;

    static {
        try (FileInputStream file = new FileInputStream("src/test/resources/config.properties")) {
            Properties properties = new Properties();
            properties.load(file);
            token = properties.getProperty("bearerToken");
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Fail to load bearer token from properties file...");
        }
    }

    public static String getToken() {
        return token;
    }
}

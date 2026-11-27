package config;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class TestConfig {
    private static final Properties PROPS = new Properties();
    private TestConfig(){}

    static {
        try (InputStream input = TestConfig.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("Файл config.properties не найден в resources!");
            }
            PROPS.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Ошибка при чтении config.properties", e);
        }
    }
    public static String getWebBaseUrl() {
        return PROPS.getProperty("web.base.url");
    }

    public static String getPhoneNumber() {
        return PROPS.getProperty("phone.number");
    }

    public static String getApiBaseUrl() {
        return PROPS.getProperty("api.base.url");
    }
}

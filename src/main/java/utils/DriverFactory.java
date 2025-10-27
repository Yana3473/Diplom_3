package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.Properties;

// Драйвера для Google Chrome и Яндекс Браузера

public class DriverFactory {

    private static final String CONFIG_PATH = "src/main/resources/config.properties";

    private static String getYandexPath() {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(CONFIG_PATH)) {
            props.load(fis);
            return props.getProperty("yandex.browser.path");
        } catch (IOException e) {
            System.out.println("Не удалось прочитать config.properties, используем Chrome по умолчанию");
            return null;
        }
    }

    public static WebDriver create(String browserName) {
        browserName = browserName.toLowerCase(Locale.ROOT);

        switch (browserName) {
            case "yandex":
                WebDriverManager.chromedriver().setup();
                ChromeOptions yandex = new ChromeOptions();

                String path = getYandexPath();
                if (path != null && !path.isEmpty()) {
                    yandex.setBinary(path);
                }

                return new ChromeDriver(yandex);

            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                return new ChromeDriver();
        }
    }
}

package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.util.Locale;

// Драйвера для Google Chrome и Яндекс Браузера

public class DriverFactory {

    public static WebDriver create(String browserName) {
        browserName = browserName.toLowerCase(Locale.ROOT);

        switch (browserName) {
            case "yandex":
                WebDriverManager.chromedriver().setup();
                ChromeOptions yandex = new ChromeOptions();
                yandex.setBinary("C:\\Users\\Public\\Yandex\\YandexBrowser\\Application\\browser.exe");
                return new ChromeDriver(yandex);

            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                return new ChromeDriver();
        }
    }
}

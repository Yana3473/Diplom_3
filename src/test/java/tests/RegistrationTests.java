package tests;

import org.junit.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.LoginPage;
import pages.MainPage;
import pages.RegistrationPage;
import utils.DriverFactory;
import java.time.Duration;
import java.util.Random;

import static org.junit.Assert.*;

// Тесты регистрации нового пользователя

public class RegistrationTests {

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");
        driver = DriverFactory.create(browser);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void successfulRegistration() {
        MainPage main = new MainPage(driver);
        main.open();
        main.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.goToRegistration();

        RegistrationPage reg = new RegistrationPage(driver);
        String email = "yana" + new Random().nextInt(9999) + "@mail.ru";
        reg.setName("Yana");
        reg.setEmail(email);
        reg.setPassword("123456");
        reg.clickRegister();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Вход']")));
        assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test
    public void shortPasswordShowsError() {
        MainPage main = new MainPage(driver);
        main.open();
        main.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.goToRegistration();

        RegistrationPage reg = new RegistrationPage(driver);
        reg.setName("Yana");
        reg.setEmail("short@mail.ru");
        reg.setPassword("123");
        reg.clickRegister();

        assertEquals("Некорректный пароль", reg.getErrorText());
    }
}


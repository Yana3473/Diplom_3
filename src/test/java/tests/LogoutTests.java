package tests;

import org.junit.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.AccountPage;
import pages.LoginPage;
import pages.MainPage;
import utils.DriverFactory;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

// Тест Выход из аккаунта
public class LogoutTests {

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        driver = DriverFactory.create("chrome");
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void logoutFromAccount() {
        // Открываем главную страницу
        MainPage main = new MainPage(driver);
        main.open();

        // Нажимаем кнопку "Личный кабинет"
        main.clickAccountButton();

        // Авторизуемся
        LoginPage login = new LoginPage(driver);
        login.setEmail("yana@mail.ru");
        login.setPassword("123456");
        login.clickLogin();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath(".//button[text()='Оформить заказ']")));

        // Переходим в личный кабинет
        main.clickAccountButton();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[text()='Выход']")));

        // Нажимаем "Выход"
        AccountPage account = new AccountPage(driver);
        account.clickLogout();

        wait.until(ExpectedConditions.urlContains("/login"));
        assertTrue(driver.getCurrentUrl().contains("/login"));
    }
}

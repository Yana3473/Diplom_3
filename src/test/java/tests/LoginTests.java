package tests;

import org.junit.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.LoginPage;
import pages.MainPage;
import pages.RegistrationPage;
import pages.ForgotPasswordPage;
import utils.DriverFactory;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

// Тесты Вход 
public class LoginTests {

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        driver = DriverFactory.create("chrome");
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    // Общая проверка успешного входа
    private void assertLoggedInSuccessfully() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath(".//button[text()='Оформить заказ']")));
        assertTrue(driver.findElement(By.xpath(".//button[text()='Оформить заказ']")).isDisplayed());
    }

    // Вход по кнопке «Войти в аккаунт» на главной
    @Test
    public void loginFromMainPage() {
        MainPage main = new MainPage(driver);
        main.open();
        main.clickLoginButton();

        LoginPage login = new LoginPage(driver);
        login.setEmail("yana@mail.ru");
        login.setPassword("123456");
        login.clickLogin();

        assertLoggedInSuccessfully();
    }

    // Вход через кнопку «Личный кабинет»
    @Test
    public void loginFromAccountButton() {
        MainPage main = new MainPage(driver);
        main.open();
        main.clickAccountButton();

        LoginPage login = new LoginPage(driver);
        login.setEmail("yana@mail.ru");
        login.setPassword("123456");
        login.clickLogin();

        assertLoggedInSuccessfully();
    }

    // Вход через кнопку в форме регистрации
    @Test
    public void loginFromRegistrationForm() {
        MainPage main = new MainPage(driver);
        main.open();
        main.clickLoginButton();

        LoginPage login = new LoginPage(driver);
        login.goToRegistration();

        RegistrationPage reg = new RegistrationPage(driver);
        reg.clickLoginFromRegistration();

        LoginPage loginAgain = new LoginPage(driver);
        loginAgain.setEmail("yana@mail.ru");
        loginAgain.setPassword("123456");
        loginAgain.clickLogin();

        assertLoggedInSuccessfully();
    }

    // Вход через кнопку в форме восстановления пароля
    @Test
    public void loginFromPasswordForgotForm() {
        MainPage main = new MainPage(driver);
        main.open();
        main.clickLoginButton(); // открываем форму входа

        LoginPage login = new LoginPage(driver);
        login.goToForgotPassword(); // кликаем "Восстановить пароль"

        ForgotPasswordPage restore = new ForgotPasswordPage(driver);
        restore.clickLoginButton(); // кликаем "Войти" со страницы восстановления

        LoginPage loginAgain = new LoginPage(driver);
        loginAgain.setEmail("yana@mail.ru");
        loginAgain.setPassword("123456");
        loginAgain.clickLogin();

        assertLoggedInSuccessfully();
    }
}

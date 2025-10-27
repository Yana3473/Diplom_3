package tests;

import org.junit.*;
import org.openqa.selenium.WebDriver;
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

        assertTrue("Не удалось войти — кнопка 'Оформить заказ' не найдена",
                main.isOrderButtonDisplayed());

        // Переходим в личный кабинет
        main.clickAccountButton();

        // Нажимаем "Выход"
        AccountPage account = new AccountPage(driver);
        account.clickLogout();

        // Проверяем, что после выхода пользователь на странице логина
        LoginPage loginPage = new LoginPage(driver);
        assertTrue("После выхода не открылся экран логина",
                loginPage.isLoginButtonVisible());
    }
}

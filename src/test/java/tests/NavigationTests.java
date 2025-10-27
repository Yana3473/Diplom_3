package tests;

import org.junit.*;
import org.openqa.selenium.WebDriver;
import pages.AccountPage;
import pages.MainPage;
import utils.DriverFactory;

import static org.junit.Assert.assertTrue;

// Переход из личного кабинета в конструктор

public class NavigationTests {
    private WebDriver driver;

    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");
        driver = DriverFactory.create(browser);
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void goToAccountAndBackToConstructor() {
        MainPage main = new MainPage(driver);
        main.open();
        main.clickAccountButton();
        assertTrue(driver.getCurrentUrl().contains("/login"));

        AccountPage acc = new AccountPage(driver);
        acc.clickConstructor();
        assertTrue(driver.getCurrentUrl().contains("/"));
    }
}

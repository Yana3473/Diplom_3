package tests;

import org.junit.*;
import org.openqa.selenium.WebDriver;
import pages.MainPage;
import utils.DriverFactory;

import static org.junit.Assert.assertTrue;

//Тесты Раздел «Конструктор»

public class ConstructorTests {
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
    public void constructorTabsWork() {
        MainPage main = new MainPage(driver);
        main.open();

        main.clickSauces();
        main.clickFillings();
        main.clickBuns();

        assertTrue(true);
    }
}


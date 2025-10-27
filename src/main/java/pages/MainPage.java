package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

// Главная страница сайта Stellar Burgers.

public class MainPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локаторы элементов
    private final By loginButton = By.xpath("//button[text()='Войти в аккаунт']");
    private final By accountButton = By.xpath("//p[text()='Личный Кабинет']");
    private final By constructorButton = By.xpath("//p[text()='Конструктор']");
    private final By logo = By.className("AppHeader_header__logo__2D0X2");

    // Локаторы разделов конструктора
    private final By bunsTab = By.xpath("//span[text()='Булки']");
    private final By saucesTab = By.xpath("//span[text()='Соусы']");
    private final By fillingsTab = By.xpath("//span[text()='Начинки']");

    // Локатор кнопки оформления заказа (для проверки успешного входа)
    private final By orderButton = By.xpath("//button[text()='Оформить заказ']");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @Step("Открыть главную страницу")
    public void open() {
        driver.get("https://stellarburgers.education-services.ru/");
    }

    @Step("Клик по кнопке 'Войти в аккаунт'")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    @Step("Клик по Личный кабинет'")
    public void clickAccountButton() {
        driver.findElement(accountButton).click();
    }

    @Step("Клик по 'Конструктор'")
    public void clickConstructorButton() {
        driver.findElement(constructorButton).click();
    }


    // Методы для проверки разделов конструктора

    @Step("Переход в раздел 'Булки'")
    public void clickBuns() { driver.findElement(bunsTab).click(); }

    @Step("Переход в раздел 'Соусы'")
    public void clickSauces() { driver.findElement(saucesTab).click(); }

    @Step("Переход в раздел 'Начинки'")
    public void clickFillings() { driver.findElement(fillingsTab).click(); }

    @Step("Проверить, что отображается кнопка 'Оформить заказ'")
    public boolean isOrderButtonDisplayed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderButton));
        return driver.findElement(orderButton).isDisplayed();
    }
}


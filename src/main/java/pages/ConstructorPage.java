package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

//Раздел "Конструктор" бургеров

public class ConstructorPage {
    private final WebDriver driver;

    private final By bunsTab = By.xpath("//span[text()='Булки']");
    private final By saucesTab = By.xpath("//span[text()='Соусы']");
    private final By fillingsTab = By.xpath("//span[text()='Начинки']");

    public ConstructorPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Клик по разделу 'Булки'")
    public void clickBuns() { driver.findElement(bunsTab).click(); }

    @Step("Клик по разделу 'Соусы'")
    public void clickSauces() { driver.findElement(saucesTab).click(); }

    @Step("Клик по разделу 'Начинки'")
    public void clickFillings() { driver.findElement(fillingsTab).click(); }
}

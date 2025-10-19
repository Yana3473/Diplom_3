package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

//Личный кабинет пользователя.

public class AccountPage {
    private final WebDriver driver;

    private final By logoutButton = By.xpath("//button[text()='Выход']");
    private final By constructorButton = By.xpath("//p[text()='Конструктор']");
    private final By logo = By.className("AppHeader_header__logo__2D0X2");

    public AccountPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Клик по кнопке 'Выход'")
    public void clickLogout() {
        driver.findElement(logoutButton).click();
    }

    @Step("Клик по 'Конструктор'")
    public void clickConstructor() {
        driver.findElement(constructorButton).click();
    }

}

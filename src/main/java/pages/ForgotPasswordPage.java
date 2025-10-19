package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

// Страница восстановления пароля (форма "Восстановить пароль").

public class ForgotPasswordPage {

    private final WebDriver driver;

    // Поле ввода e-mail
    private final By emailField = By.xpath(".//input[@name='name']");
    // Кнопка восстановления пароля
    private final By forgotButton = By.xpath(".//button[text()='Восстановить']");
    // Кнопка/ссылка "Войти"
    private final By loginButton = By.xpath(".//a[text()='Войти']");

    public ForgotPasswordPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Перейти по ссылке 'Войти' со страницы восстановления пароля")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }
}


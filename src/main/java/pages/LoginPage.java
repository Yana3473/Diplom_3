package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

//Страница авторизации

public class LoginPage {
    private final WebDriver driver;

    private final By emailField = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordField = By.xpath("//input[@type='password']");
    private final By loginButton = By.xpath("//button[text()='Войти']");
    private final By registerLink = By.xpath("//a[text()='Зарегистрироваться']");
    private final By forgotPasswordLink = By.xpath("//a[text()='Восстановить пароль']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Ввести email: {email}")
    public void setEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Ввести пароль")
    public void setPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Нажать кнопку 'Войти'")
    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    @Step("Перейти к регистрации")
    public void goToRegistration() {
        driver.findElement(registerLink).click();
    }

    @Step("Перейти на страницу восстановления пароля")
    public void goToForgotPassword() {
        driver.findElement(forgotPasswordLink).click();
    }
}


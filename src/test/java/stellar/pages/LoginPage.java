package stellar.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import stellar.api.UserData;

public class LoginPage extends BasePage {
    private final By emailInput = By.xpath("//label[normalize-space()='Email']/following-sibling::input");
    private final By passwordInput = By.cssSelector("input[type='password']");
    private final By loginButton = By.xpath("//button[normalize-space()='Войти']");
    private final By registrationLink = By.linkText("Зарегистрироваться");
    private final By recoveryLink = By.linkText("Восстановить пароль");
    private final By heading = By.xpath("//h2[normalize-space()='Вход']");
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Ввести данные пользователя и войти")
    public void login(UserData user) {
        fill(emailInput, user.email);
        fill(passwordInput, user.password);
        click(loginButton);
    }

    @Step("Открыть форму регистрации")
    public void clickRegistration() {
        click(registrationLink);
    }

    @Step("Открыть форму восстановления пароля")
    public void clickRecovery() {
        click(recoveryLink);
    }

    @Step("Проверить, что форма входа открыта")
    public boolean isOpen() {
        return pathIs("/login") && visible(heading);
    }
}

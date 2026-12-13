package stellar.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import stellar.api.UserData;

public class RegistrationPage extends BasePage {
    private final By nameInput = By.xpath("//label[normalize-space()='Имя']/following-sibling::input");
    private final By emailInput = By.xpath("//label[normalize-space()='Email']/following-sibling::input");
    private final By passwordInput = By.cssSelector("input[type='password']");
    private final By registrationButton = By.xpath("//button[normalize-space()='Зарегистрироваться']");
    private final By loginLink = By.linkText("Войти");
    private final By passwordError = By.xpath("//*[normalize-space()='Некорректный пароль' and contains(@class,'input__error')]");
    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    @Step("Заполнить форму регистрации и отправить")
    public void register(UserData user) {
        fill(nameInput, user.name);
        fill(emailInput, user.email);
        fill(passwordInput, user.password);
        click(registrationButton);
    }

    @Step("Нажать Войти на форме регистрации")
    public void clickLogin() {
        click(loginLink);
    }

    @Step("Проверить ошибку некорректного пароля")
    public boolean hasPasswordError() {
        return visible(passwordError);
    }

    @Step("Проверить, что форма открыта")
    public boolean isOpen() {
        return pathIs("/register");
    }
}

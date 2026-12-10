package stellar.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RecoveryPage extends BasePage {
    private final By loginLink = By.linkText("Войти");
    public RecoveryPage(WebDriver driver) {
        super(driver);
    }

    @Step("Нажать Войти на форме восстановления пароля")
    public void clickLogin() {
        click(loginLink);
    }

    @Step("Проверить, что форма открыта")
    public boolean isOpen() {
        return pathIs("/forgot-password");
    }
}

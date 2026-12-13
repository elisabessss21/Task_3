package stellar.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProfilePage extends BasePage {
    private final By profileLink = By.linkText("Профиль");
    private final By logoutButton = By.xpath("//button[normalize-space()='Выход']");
    private final By nameInput = By.xpath("//label[normalize-space()='Имя']/following-sibling::input");
    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверить личный кабинет пользователя")
    public boolean isOpen(String name) {
        return pathIs("/account/profile") && visible(profileLink) &&
                wait.until(d -> name.equals(d.findElement(nameInput).getAttribute("value")));
    }

    @Step("Выйти из аккаунта")
    public void logout() {
        click(logoutButton);
    }
}

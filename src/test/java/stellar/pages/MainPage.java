package stellar.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import stellar.api.UserClient;

public class MainPage extends BasePage {
    private final By loginButton = By.xpath("//button[normalize-space()='Войти в аккаунт']");
    private final By accountLink = By.cssSelector("header a[href='/account'], header a[href='/account/profile']");
    private final By constructorLink = By.xpath("//a[normalize-space()='Конструктор']");
    private final By logo = By.cssSelector("header div[class*='logo'] a");
    private final By orderButton = By.xpath("//button[normalize-space()='Оформить заказ']");
    private final By constructorHeading = By.xpath("//h1[normalize-space()='Соберите бургер']");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть главную страницу")
    public void open() {
        driver.get(UserClient.BASE_URL + "/");
        visible(constructorHeading);
    }

    @Step("Нажать Войти в аккаунт")
    public void clickLogin() {
        click(loginButton);
    }

    @Step("Нажать Личный кабинет")
    public void clickAccount() {
        click(accountLink);
    }

    @Step("Нажать Конструктор")
    public void clickConstructor() {
        click(constructorLink);
    }

    @Step("Нажать логотип Stellar Burgers")
    public void clickLogo() {
        click(logo);
    }

    @Step("Проверить, что конструктор открыт")
    public boolean isConstructorOpen() {
        return pathIs("/") && visible(constructorHeading);
    }

    @Step("Проверить успешный вход")
    public boolean isLoggedIn() {
        return isConstructorOpen() && visible(orderButton);
    }

    @Step("Проверить, что пользователь не авторизован")
    public boolean isLoggedOut() {
        return isConstructorOpen() && visible(loginButton);
    }

    private By tab(String name) {
        return By.xpath("//div[contains(@class,'tab_tab__')][span[normalize-space()='" + name + "']]");
    }

    @Step("Перейти к разделу {name}")
    public void selectTab(String name) {
        click(tab(name));
    }

    @Step("Проверить активность раздела {name}")
    public boolean isTabActive(String name) {
        return wait.until(d -> d.findElement(tab(name)).getAttribute("class").contains("tab_tab_type_current"));
    }
}

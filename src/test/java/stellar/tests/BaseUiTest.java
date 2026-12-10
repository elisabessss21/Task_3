package stellar.tests;

import io.qameta.allure.Step;
import io.qameta.allure.Allure;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import stellar.api.UserClient;
import stellar.api.UserData;
import stellar.browser.DriverFactory;
import stellar.pages.*;
import static org.hamcrest.Matchers.is;

abstract class BaseUiTest {
    protected WebDriver driver;
    protected MainPage main;
    protected LoginPage login;
    protected RegistrationPage registration;
    protected ProfilePage profile;
    protected RecoveryPage recovery;
    protected final UserClient users = new UserClient();
    protected UserData user;
    protected boolean cleanupUser;

    @BeforeEach
    @Step("Открыть браузер и главную страницу")
    void setUp() {
        String browser = System.getProperty("browser", "chrome");
        Allure.label("tag", browser);
        Allure.parameter("browser", browser);
        driver = DriverFactory.create(browser);
        main = new MainPage(driver);
        login = new LoginPage(driver);
        registration = new RegistrationPage(driver);
        profile = new ProfilePage(driver);
        recovery = new RecoveryPage(driver);
        main.open();
    }

    @Step("Создать тестового пользователя через API")
    protected void createUser() {
        user = UserData.random();
        Response response = users.register(user.registration());
        cleanupUser = response.statusCode() == 200;
        response.then().statusCode(200).body("success", is(true));
    }

    @Step("Войти в аккаунт через главную страницу")
    protected void loginFromMain() {
        main.clickLogin();
        login.login(user);
    }

    @AfterEach
    @Step("Закрыть браузер и удалить тестовые данные")
    void tearDown() {
        try {
            if (driver != null) driver.quit();
        } finally {
            if (cleanupUser) {
                Response response = users.login(user.credentials());
                response.then().statusCode(200).body("success", is(true));
                users.delete(response.jsonPath().getString("accessToken")).then().statusCode(202).body("success", is(true));
            }
        }
    }
}

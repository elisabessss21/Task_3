package stellar.tests;

import io.qameta.allure.Description;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LoginTest extends BaseUiTest {
    @BeforeEach
    void register() {
        createUser();
    }

    @Test
    @Description("Проверка успешной авторизации зарегистрированного пользователя через кнопку входа на главной странице.")
    void loginFromMainPage() {
        loginFromMain();
        assertTrue(main.isLoggedIn());
    }

    @Test
    @Description("Проверка успешной авторизации пользователя через переход в личный кабинет.")
    void loginFromAccountLink() {
        main.clickAccount();
        login.login(user);
        assertTrue(main.isLoggedIn());
    }

    @Test
    @Description("Проверка успешной авторизации пользователя через переход к форме входа со страницы регистрации.")
    void loginFromRegistrationForm() {
        main.clickLogin();
        login.clickRegistration();
        assertTrue(registration.isOpen());
        registration.clickLogin();
        login.login(user);
        assertTrue(main.isLoggedIn());
    }

    @Test
    @Description("Проверка успешной авторизации пользователя через переход к форме входа со страницы восстановления пароля.")
    void loginFromRecoveryForm() {
        main.clickLogin();
        login.clickRecovery();
        assertTrue(recovery.isOpen());
        recovery.clickLogin();
        login.login(user);
        assertTrue(main.isLoggedIn());
    }
}

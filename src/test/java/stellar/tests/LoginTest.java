package stellar.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LoginTest extends BaseUiTest {
    @BeforeEach
    void register() {
        createUser();
    }

    @Test
    void loginFromMainPage() {
        loginFromMain();
        assertTrue(main.isLoggedIn());
    }

    @Test
    void loginFromAccountLink() {
        main.clickAccount();
        login.login(user);
        assertTrue(main.isLoggedIn());
    }

    @Test
    void loginFromRegistrationForm() {
        main.clickLogin();
        login.clickRegistration();
        assertTrue(registration.isOpen());
        registration.clickLogin();
        login.login(user);
        assertTrue(main.isLoggedIn());
    }

    @Test
    void loginFromRecoveryForm() {
        main.clickLogin();
        login.clickRecovery();
        assertTrue(recovery.isOpen());
        recovery.clickLogin();
        login.login(user);
        assertTrue(main.isLoggedIn());
    }
}

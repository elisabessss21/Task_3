package stellar.tests;

import org.junit.jupiter.api.Test;
import stellar.api.UserData;

import static org.junit.jupiter.api.Assertions.assertTrue;

class RegistrationTest extends BaseUiTest {
    @Test
    void registerWithValidData() {
        user = UserData.random();
        main.clickLogin();
        login.clickRegistration();
        assertTrue(registration.isOpen());
        try {
            registration.register(user);
            assertTrue(login.isOpen());
            login.login(user);
            assertTrue(main.isLoggedIn());
        } finally {
            cleanupUser = users.login(user.credentials()).statusCode() == 200;
        }
    }

    @Test
    void registrationWithShortPasswordShowsError() {
        UserData random = UserData.random();
        user = new UserData(random.email, "12345", random.name);
        main.clickLogin();
        login.clickRegistration();
        assertTrue(registration.isOpen());
        try {
            registration.register(user);
            assertTrue(registration.hasPasswordError());
        } finally {
            cleanupUser = users.login(user.credentials()).statusCode() == 200;
        }
    }
}

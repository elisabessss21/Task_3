package stellar.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProfileNavigationTest extends BaseUiTest {
    @BeforeEach
    void registerAndLogin() {
        createUser(); loginFromMain();
        assertTrue(main.isLoggedIn());
    }

    @Test
    void opensProfileFromAccountLink() {
        main.clickAccount();
        assertTrue(profile.isOpen(user.name));
    }

    @Test
    void opensConstructorFromProfileByLink() {
        main.clickAccount();
        assertTrue(profile.isOpen(user.name));
        main.clickConstructor();
        assertTrue(main.isConstructorOpen());
    }

    @Test
    void opensConstructorFromProfileByLogo() {
        main.clickAccount();
        assertTrue(profile.isOpen(user.name));
        main.clickLogo();
        assertTrue(main.isConstructorOpen());
    }

    @Test
    void logsOutFromProfile() {
        main.clickAccount();
        assertTrue(profile.isOpen(user.name));
        profile.logout();
        assertTrue(login.isOpen());
        main.clickConstructor();
        assertTrue(main.isLoggedOut());
    }
}

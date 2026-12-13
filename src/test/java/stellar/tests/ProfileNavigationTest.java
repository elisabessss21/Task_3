package stellar.tests;

import io.qameta.allure.Description;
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
    @Description("Проверка открытия личного кабинета авторизованного пользователя и отображения его имени.")
    void opensProfileFromAccountLink() {
        main.clickAccount();
        assertTrue(profile.isOpen(user.name));
    }

    @Test
    @Description("Проверка перехода из личного кабинета на страницу конструктора по соответствующей ссылке.")
    void opensConstructorFromProfileByLink() {
        main.clickAccount();
        assertTrue(profile.isOpen(user.name));
        main.clickConstructor();
        assertTrue(main.isConstructorOpen());
    }

    @Test
    @Description("Проверка перехода из личного кабинета на страницу конструктора при нажатии на логотип Stellar Burgers.")
    void opensConstructorFromProfileByLogo() {
        main.clickAccount();
        assertTrue(profile.isOpen(user.name));
        main.clickLogo();
        assertTrue(main.isConstructorOpen());
    }

    @Test
    @Description("Проверка выхода пользователя из аккаунта через личный кабинет, открытия формы входа и отсутствия авторизации в конструкторе.")
    void logsOutFromProfile() {
        main.clickAccount();
        assertTrue(profile.isOpen(user.name));
        profile.logout();
        assertTrue(login.isOpen());
        main.clickConstructor();
        assertTrue(main.isLoggedOut());
    }
}

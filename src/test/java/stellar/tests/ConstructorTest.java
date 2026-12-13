package stellar.tests;

import io.qameta.allure.Description;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConstructorTest extends BaseUiTest {
    @Test
    @Description("Проверка переключения конструктора из раздела «Соусы» в раздел «Булки» и активности соответствующих вкладок.")
    void switchesToBuns() {
        main.selectTab("Соусы");
        assertTrue(main.isTabActive("Соусы"));
        main.selectTab("Булки");
        assertTrue(main.isTabActive("Булки"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Соусы", "Начинки"})
    @Description("Проверка перехода к разделам «Соусы» и «Начинки» и активности выбранной вкладки конструктора.")
    void switchesToIngredientSection(String section) {
        main.selectTab(section);
        assertTrue(main.isTabActive(section));
    }
}

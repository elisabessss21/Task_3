package stellar.tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConstructorTest extends BaseUiTest {
    @Test
    void switchesToBuns() {
        main.selectTab("Соусы");
        assertTrue(main.isTabActive("Соусы"));
        main.selectTab("Булки");
        assertTrue(main.isTabActive("Булки"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Соусы", "Начинки"})
    void switchesToIngredientSection(String section) {
        main.selectTab(section);
        assertTrue(main.isTabActive(section));
    }
}

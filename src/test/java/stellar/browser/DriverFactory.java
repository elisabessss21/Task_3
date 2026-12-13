package stellar.browser;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

public class DriverFactory {
    @Step("Запустить браузер {browser}")
    public static WebDriver create(String browser) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1440,1000");
        switch (browser) {
            case "chrome":
                String chromeDriver = System.getProperty("chrome.driver");
                return chromeDriver == null ? new ChromeDriver(options) : createDriver(options, chromeDriver);
            case "yandex":
                String binary = System.getProperty("yandex.binary");
                String driver = System.getProperty("yandex.driver");
                if (binary == null || !Files.isRegularFile(Path.of(binary)) || driver == null) {
                    throw new IllegalArgumentException("Укажите существующие файлы -Dyandex.binary и -Dyandex.driver");
                }
                options.setBinary(binary);
                return createDriver(options, driver);
            default:
                throw new IllegalArgumentException("Unknown browser: " + browser);
        }
    }

    private static WebDriver createDriver(ChromeOptions options, String driver) {
        File executable = new File(driver);
        if (!executable.isFile()) {
            throw new IllegalArgumentException("Драйвер не найден: " + driver);
        }
        ChromeDriverService service = new ChromeDriverService.Builder()
                .usingDriverExecutable(executable).build();
        return new ChromeDriver(service, options);
    }
}

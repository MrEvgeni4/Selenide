package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.junit5.AllureJunit5;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.chrome.ChromeOptions;

@ExtendWith(AllureJunit5.class)
public class BaseTest {

    protected final String baseUrl = System.getProperty(
            "base.url",
            System.getenv().getOrDefault("BASE_URL", "https://bonigarcia.dev/selenium-webdriver-java"));

    @BeforeEach
    void setup() {
        Configuration.baseUrl = baseUrl;
        Configuration.timeout = 8000;
        Configuration.pageLoadTimeout = 30_000;
        Configuration.browserSize = "1920x1080";

        Configuration.browser = System.getProperty(
                "browser",
                System.getenv().getOrDefault("BROWSER", "chrome"));

        String remoteUrl = System.getProperty(
                "selenium.remote.url",
                System.getenv().getOrDefault("SELENIUM_REMOTE_URL", ""));
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            Configuration.remote = remoteUrl;
        } else {
            Configuration.remote = null;
        }

        if ("chrome".equalsIgnoreCase(Configuration.browser)) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            Configuration.browserCapabilities = options;
        }

        SelenideLogger.addListener("allure", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true));
    }

    @AfterEach
    void tearDown() {
        try {
            Selenide.closeWebDriver();
        } finally {
            SelenideLogger.removeListener("allure");
        }
    }
}

package pages;

import com.codeborne.selenide.SelenideElement;
import pages.components.Footer;
import pages.components.Header;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class MainPage {

    private final SelenideElement webFormLink = $("a[href='web-form.html']");

    private final SelenideElement loginFormLink = $("a[href='login-form.html']");

    public static MainPage openPage() {
        open("/index.html");
        return new MainPage().waitForLoaded();
    }

    public MainPage waitForLoaded() {
        webFormLink.shouldBe(visible);
        return this;
    }

    public WebFormPage goToWebForm() {
        webFormLink.click();
        return new WebFormPage().waitForLoaded();
    }

    public LoginFormPage goToLoginForm() {
        loginFormLink.click();
        return new LoginFormPage().waitForLoaded();
    }

    public Header header() {
        return new Header();
    }

    public Footer footer() {
        return new Footer();
    }
}

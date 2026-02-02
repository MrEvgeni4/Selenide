package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.WebDriverRunner.url;

public class LoginFormPage {

    private final SelenideElement title = $("h1.display-6");
    private final SelenideElement username = $("#username");
    private final SelenideElement password = $("#password");
    private final SelenideElement submit = $("button[type='submit']");
    private final SelenideElement invalidAlert = $("#invalid");

    public static LoginFormPage openPage() {
        open("/login-form.html");
        return new LoginFormPage().waitForLoaded();
    }

    public LoginFormPage waitForLoaded() {
        title.shouldBe(visible);
        return this;
    }

    public String titleLoginText() {
        return title.shouldBe(visible).getText();
    }

    public String usernameType() {
        return username.getAttribute("type");
    }

    public String passwordType() {
        return password.getAttribute("type");
    }

    public String submitType() {
        return submit.getAttribute("type");
    }

    public LoginSuccessPage loginValid(String user, String pass) {
        username.shouldBe(visible).setValue(user);
        password.shouldBe(visible).setValue(pass);
        submit.click();

        return new LoginSuccessPage().waitForLoaded();
    }

    public LoginFormPage loginInvalid(String user, String pass) {
        username.shouldBe(visible).setValue(user);
        password.shouldBe(visible).setValue(pass);
        submit.click();

        invalidAlert.shouldBe(visible);
        return this;
    }

    public String invalidText() {
        return invalidAlert.shouldBe(visible).getText();
    }

    public boolean isOnSuccessUrl() {
        return url().contains("login-sucess.html");
    }
}

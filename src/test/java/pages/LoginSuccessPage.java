package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class LoginSuccessPage {

    private final SelenideElement title = $("h1.display-6");
    private final SelenideElement successAlert = $("#success");

    public LoginSuccessPage waitForLoaded() {
        successAlert.shouldBe(visible);
        return this;
    }

    public String titleSuccessText() {
        return title.shouldBe(visible).getText();
    }

    public String successText() {
        return successAlert.shouldBe(visible).getText();
    }
}

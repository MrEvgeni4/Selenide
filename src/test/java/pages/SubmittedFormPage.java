package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class SubmittedFormPage {

    private final SelenideElement title = $("h1.display-6");

    public SubmittedFormPage waitForLoaded() {
        title.shouldBe(visible).shouldHave(text("Form submitted"));
        return this;
    }

    public String titleText() {
        return title.shouldBe(visible).getText();
    }
}

package pages.components;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class Header {

    private final SelenideElement title = $("h1");

    public String titleText() {
        return title.shouldBe(visible).getText();
    }
}

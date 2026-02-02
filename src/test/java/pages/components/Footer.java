package pages.components;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class Footer {

    private final SelenideElement authorLink = $("footer.footer a[href*='bonigarcia.dev']");

    public String authorText() {
        return authorLink.shouldBe(visible).getText().trim();
    }

    public String authorHref() {
        return authorLink.shouldBe(visible).getAttribute("href");
    }
}

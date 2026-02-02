package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;

import java.io.File;
import java.util.List;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

public class WebFormPage {

    private final SelenideElement title = $("h1.display-6");

    private final SelenideElement textInput = $("#my-text-id");
    private final SelenideElement passwordInput = $("[name='my-password']");
    private final SelenideElement textArea = $("[name='my-textarea']");

    private final SelenideElement disabledInput = $("[name='my-disabled']");
    private final SelenideElement readonlyInput = $("[name='my-readonly']");

    private final SelenideElement selectDropdown = $("[name='my-select']");

    private final SelenideElement datalistInput = $("[name='my-datalist']");
    private final ElementsCollection datalistOptions = $$("datalist#my-options option");

    private final SelenideElement fileInput = $("[name='my-file']");

    private final ElementsCollection checkboxInputs = $$("input[type='checkbox'][name='my-check']");
    private final SelenideElement checkedCheckbox = $("#my-check-1");
    private final SelenideElement defaultCheckbox = $("#my-check-2");

    private final SelenideElement radio1 = $("#my-radio-1");
    private final SelenideElement radio2 = $("#my-radio-2");

    private final SelenideElement submitButton = $("button[type='submit']");

    private final SelenideElement colorPicker = $("[name='my-colors']");
    private final SelenideElement datePicker = $("[name='my-date']");
    private final SelenideElement rangeSlider = $("[name='my-range']");

    public static WebFormPage openPage() {
        open("/web-form.html");
        return new WebFormPage().waitForLoaded();
    }

    public WebFormPage waitForLoaded() {
        title.shouldBe(visible);
        return this;
    }

    public String titleWebText() {
        return title.shouldBe(visible).getText();
    }

    public WebFormPage setTextInput(String value) {
        textInput.shouldBe(visible).setValue(value);
        return this;
    }

    public String textInputValue() {
        return textInput.getValue();
    }

    public String passwordType() {
        return passwordInput.getAttribute("type");
    }

    public WebFormPage setPassword(String value) {
        passwordInput.shouldBe(visible).setValue(value);
        return this;
    }

    public String passwordValue() {
        return passwordInput.getValue();
    }

    public WebFormPage setTestArea(String value) {
        textArea.shouldBe(visible).setValue(value);
        return this;
    }

    public WebFormPage setTextareaMultiline(String line1, String line2) {
        textArea.shouldBe(visible).setValue(line1 + "\n" + line2);
        return this;
    }

    public String textareaValue() {
        return textArea.getValue();
    }

    public boolean disabledInputEnabled() {
        return disabledInput.isEnabled();
    }

    public String disabledAtteribute() {
        return disabledInput.getAttribute("disabled");
    }

    public void sendKeysToDisabledInput(String text) {
        disabledInput.sendKeys(text);
    }

    public String readonlyAttribute() {
        return readonlyInput.getAttribute("readonly");
    }

    public boolean readonlyInputEnabled() {
        return readonlyInput.isEnabled();
    }

    public String readonlyValue() {
        return readonlyInput.getValue();
    }

    public void sendKeysToReadonlyInput(String text) {
        readonlyInput.sendKeys(text);
    }

    public String dropdownSelectedText() {
        return selectDropdown.$("option:checked").getText();
    }

    public List<String> dropdownOptionValues() {
        return selectDropdown.$$("option")
                .stream()
                .map(o -> o.getAttribute("value"))
                .toList();
    }

    public WebFormPage selectDropdownByValue(String value) {
        selectDropdown.shouldBe(visible, enabled)
                .selectOptionByValue(value);
        return this;
    }

    public String dropdownSelectedValue() {
        return selectDropdown.$("option:checked").getAttribute("value");
    }

    public List<String> datalistOptionValues() {
        return datalistOptions.stream()
                .map(o -> o.getAttribute("value"))
                .toList();
    }

    public WebFormPage setDatalistInput(String value) {
        datalistInput.shouldBe(visible).setValue(value);
        return this;
    }

    public String datalistInputValue() {
        return datalistInput.getValue();
    }

    public String fileInputType() {
        return fileInput.getAttribute("type");
    }

    public WebFormPage uploadFile(File file) {
        fileInput.uploadFile(file);
        return this;
    }

    public String fileInputValue() {
        return fileInput.getAttribute("value");
    }

    public ElementsCollection checkboxInputs() {
        return checkboxInputs;
    }

    public boolean checkedCheckboxSelected() {
        return checkedCheckbox.isSelected();
    }

    public boolean defaultCheckboxSelected() {
        return defaultCheckbox.isSelected();
    }

    public WebFormPage clickDefaultCheckbox() {
        defaultCheckbox.click();
        return this;
    }

    public String radio1Type() {
        return radio1.getAttribute("type");
    }

    public String radio2Type() {
        return radio2.getAttribute("type");
    }

    public String radio1Name() {
        return radio1.getAttribute("name");
    }

    public String radio2Name() {
        return radio2.getAttribute("name");
    }

    public boolean radio1Selected() {
        return radio1.isSelected();
    }

    public boolean radio2Selected() {
        return radio2.isSelected();
    }

    public WebFormPage clickRadio1() {
        radio1.click();
        return this;
    }

    public WebFormPage clickRadio2() {
        radio2.click();
        return this;
    }

    public String radio1LabelText() {
        return radio1.parent().getText();
    }

    public String radio2LabelText() {
        return radio2.parent().getText();
    }

    public boolean submitDisplayed() {
        return submitButton.isDisplayed();
    }

    public boolean submitEnabled() {
        return submitButton.isEnabled();
    }

    public String submitText() {
        return submitButton.getText();
    }

    public String submitType() {
        return submitButton.getAttribute("type");
    }

    public SubmittedFormPage submit() {
        submitButton.click();
        return new SubmittedFormPage().waitForLoaded();
    }

    public String colorType() {
        return colorPicker.getAttribute("type");
    }

    public String colorValue() {
        return colorPicker.getValue();
    }

    public WebFormPage setColor(String hex) {
        colorPicker.shouldBe(visible).setValue(hex);
        return this;
    }

    public String dateType() {
        return datePicker.getAttribute("type");
    }

    public String dataName() {
        return datePicker.getAttribute("name");
    }

    public WebFormPage setDate(String value) {
        datePicker.shouldBe(visible).setValue(value);
        return this;
    }

    public String dateValue() {
        return datePicker.getValue();
    }

    public String rangeType() {
        return rangeSlider.getAttribute("type");
    }

    public String rangeName() {
        return rangeSlider.getAttribute("name");
    }

    public String rangeMin() {
        return rangeSlider.getAttribute("min");
    }

    public String rangeMax() {
        return rangeSlider.getAttribute("max");
    }

    public String rangeStep() {
        return rangeSlider.getAttribute("step");
    }

    public int rangeValue() {
        return Integer.parseInt(rangeSlider.getAttribute("value"));
    }

    public WebFormPage moveRangeTo(int targetValue) {
        rangeSlider.click();

        int actual = rangeValue();
        Keys direction = (targetValue < actual) ? Keys.ARROW_LEFT : Keys.ARROW_RIGHT;

        while (actual != targetValue) {
            rangeSlider.sendKeys(direction);
            actual = rangeValue();
        }
        return this;
    }

    public WebFormPage pressRangeRight(int num) {
        rangeSlider.click();
        for (int i = 0; i < num; i++) {
            rangeSlider.sendKeys(Keys.ARROW_RIGHT);
        }
        return this;
    }

    public WebFormPage pressRangeLeft(int num) {
        rangeSlider.click();
        for (int i = 0; i < num; i++) {
            rangeSlider.sendKeys(Keys.ARROW_LEFT);
        }
        return this;
    }

    public String rangeLabelText() {
        return rangeSlider.parent().getText();
    }
}

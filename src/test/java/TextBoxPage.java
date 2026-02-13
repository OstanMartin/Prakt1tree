
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TextBoxPage extends BasePage {
    private final By USERNAME_INPUT = By.id("userName");
    private final By EMAIL_INPUT = By.id("userEmail");
    private final By CURRENT_ADDRESS_INPUT = By.id("currentAddress");
    private final By PERMANENT_ADDRESS_INPUT = By.id("permanentAddress");
    private final By SUBMIT_BUTTON = By.id("submit");
    private final By OUTPUT_DIV = By.id("output");
    private final By OUTPUT_NAME = By.cssSelector("#output #name");
    private final By OUTPUT_EMAIL = By.cssSelector("#output #email");
    private final By EMAIL_FIELD_CLASS = By.cssSelector("#userEmail.field-error");

    public TextBoxPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу Text Box")
    public TextBoxPage open() {
        driver.get("https://demoqa.com/text-box");
        return this;
    }

    @Step("Заполнить форму: имя='{0}', email='{1}', current='{2}', permanent='{3}'")
    public TextBoxPage fillForm(String name, String email, String currentAddress,
                                String permanentAddress) {
        type(USERNAME_INPUT, name);
        type(EMAIL_INPUT, email);
        type(CURRENT_ADDRESS_INPUT, currentAddress);
        type(PERMANENT_ADDRESS_INPUT, permanentAddress);
        scrollToElement(SUBMIT_BUTTON);
        click(SUBMIT_BUTTON);
        return this;
    }

    @Step("Проверить отображение блока результата")
    public boolean isOutputDisplayed() {
        return isDisplayed(OUTPUT_DIV);
    }

    @Step("Получить имя из результата")
    public String getOutputName() {
        return getText(OUTPUT_NAME).replace("Name:", "").trim();
    }

    @Step("Получить email из результата")
    public String getOutputEmail() {
        return getText(OUTPUT_EMAIL).replace("Email:", "").trim();
    }

    @Step("Проверить, что поле email содержит ошибку")
    public boolean isEmailFieldHasError() {
        return isDisplayed(EMAIL_FIELD_CLASS);
    }
}
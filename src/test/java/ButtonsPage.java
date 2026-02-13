
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class ButtonsPage extends BasePage {
    private final By DOUBLE_CLICK_BUTTON = By.id("doubleClickBtn");
    private final By RIGHT_CLICK_BUTTON = By.id("rightClickBtn");
    private final By DYNAMIC_CLICK_BUTTON = By.xpath("//button[text()='Click Me']");

    private final By DOUBLE_CLICK_MESSAGE = By.id("doubleClickMessage");
    private final By RIGHT_CLICK_MESSAGE = By.id("rightClickMessage");
    private final By DYNAMIC_CLICK_MESSAGE = By.id("dynamicClickMessage");

    private Actions actions;

    public ButtonsPage(WebDriver driver) {
        super(driver);
        this.actions = new Actions(driver);
    }

    @Step("Открыть страницу Buttons")
    public ButtonsPage open() {
        driver.get("https://demoqa.com/buttons");
        return this;
    }

    @Step("Выполнить двойной клик")
    public ButtonsPage doubleClick() {
        scrollToElement(DOUBLE_CLICK_BUTTON);
        actions.doubleClick(waitForElementVisible(DOUBLE_CLICK_BUTTON)).perform();
        return this;
    }

    @Step("Выполнить клик правой кнопкой")
    public ButtonsPage rightClick() {
        scrollToElement(RIGHT_CLICK_BUTTON);
        actions.contextClick(waitForElementVisible(RIGHT_CLICK_BUTTON)).perform();
        return this;
    }

    @Step("Выполнить обычный клик")
    public ButtonsPage dynamicClick() {
        scrollToElement(DYNAMIC_CLICK_BUTTON);
        click(DYNAMIC_CLICK_BUTTON);
        return this;
    }

    @Step("Получить текст сообщения о двойном клике")
    public String getDoubleClickMessage() {
        return getText(DOUBLE_CLICK_MESSAGE);
    }

    @Step("Получить текст сообщения о клике правой кнопкой")
    public String getRightClickMessage() {
        return getText(RIGHT_CLICK_MESSAGE);
    }

    @Step("Получить текст сообщения о динамическом клике")
    public String getDynamicClickMessage() {
        return getText(DYNAMIC_CLICK_MESSAGE);
    }
}

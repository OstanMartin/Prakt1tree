import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CheckBoxPage extends BasePage {
    private final By EXPAND_ALL_BUTTON = By.cssSelector("button[aria-label='Expand all']");
    private final By HOME_CHECKBOX = By.cssSelector("label[for='tree-node-home']");
    private final By RESULT_DIV = By.id("result");
    private final By CHECKED_ITEMS = By.cssSelector(".rct-icon-check");
    private final String CHECKBOX_BY_TEXT = "//label[contains(@for,'tree-node-%s')]";
    private final String TOGGLE_BY_TEXT = "//label[contains(@for,'tree-node-%s')]/preceding-sibling::button";

    public CheckBoxPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу Check Box")
    public CheckBoxPage open() {
        driver.get("https://demoqa.com/checkbox");
        return this;
    }

    @Step("Развернуть все элементы")
    public CheckBoxPage expandAll() {
        click(EXPAND_ALL_BUTTON);
        return this;
    }

    @Step("Выбрать чекбокс: {itemName}")
    public CheckBoxPage checkItem(String itemName) {
        By checkbox = By.xpath(String.format(CHECKBOX_BY_TEXT,
                itemName.toLowerCase().replace(" ", "")));
        scrollToElement(checkbox);
        click(checkbox);
        return this;
    }

    @Step("Проверить, что чекбокс выбран: {itemName}")
    public boolean isItemChecked(String itemName) {
        By checkbox = By.xpath(String.format(CHECKBOX_BY_TEXT,
                itemName.toLowerCase().replace(" ", "")));
        return getAttribute(checkbox, "class").contains("checked");
    }

    @Step("Получить текст результата")
    public String getResultText() {
        return getText(RESULT_DIV);
    }

    @Step("Получить количество выбранных элементов")
    public int getCheckedItemsCount() {
        return driver.findElements(CHECKED_ITEMS).size();
    }
}

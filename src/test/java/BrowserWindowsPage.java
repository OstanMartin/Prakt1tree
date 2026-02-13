import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.ArrayList;
public class BrowserWindowsPage extends BasePage {
    private final By NEW_TAB_BUTTON = By.id("tabButton");
    private final By NEW_WINDOW_BUTTON = By.id("windowButton");
    private final By SAMPLE_HEADING = By.id("sampleHeading");

    public BrowserWindowsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу Browser Windows")
    public BrowserWindowsPage open() {
        driver.get("https://demoqa.com/browser-windows");
        return this;
    }

    @Step("Открыть новую вкладку")
    public BrowserWindowsPage openNewTab() {
        click(NEW_TAB_BUTTON);
        return this;
    }

    @Step("Переключиться на новую вкладку по индексу: {index}")
    public BrowserWindowsPage switchToTab(int index) {
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(index));
        return this;
    }

    @Step("Закрыть текущую вкладку и вернуться на исходную")
    public BrowserWindowsPage closeCurrentTabAndSwitchBack() {
        driver.close();
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(0));
        return this;
    }

    @Step("Получить заголовок на новой вкладке")
    public String getSampleHeading() {
        return getText(SAMPLE_HEADING);
    }

    @Step("Проверить, что заголовок отображается")
    public boolean isSampleHeadingDisplayed() {
        return isDisplayed(SAMPLE_HEADING);
    }
}

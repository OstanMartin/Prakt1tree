import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AlertsPage extends BasePage {
    private final By ALERT_BUTTON = By.id("alertButton");
    private final By TIMER_ALERT_BUTTON = By.id("timerAlertButton");
    private final By CONFIRM_BUTTON = By.id("confirmButton");
    private final By PROMPT_BUTTON = By.id("promtButton");

    private final By CONFIRM_RESULT = By.id("confirmResult");
    private final By PROMPT_RESULT = By.id("promptResult");

    public AlertsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу Alerts")
    public AlertsPage open() {
        driver.get("https://demoqa.com/alerts");
        return this;
    }

    @Step("Нажать на кнопку для обычного алерта и принять его")
    public AlertsPage acceptAlert() {
        click(ALERT_BUTTON);
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
        return this;
    }

    @Step("Нажать на кнопку для алерта с таймером и принять его")
    public AlertsPage acceptTimerAlert() {
        click(TIMER_ALERT_BUTTON);
        Alert alert = wait.withTimeout(java.time.Duration.ofSeconds(10))
                .until(ExpectedConditions.alertIsPresent());
        alert.accept();
        return this;
    }

    @Step("Нажать на кнопку Confirm и отменить")
    public AlertsPage dismissConfirm() {
        click(CONFIRM_BUTTON);
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.dismiss();
        return this;
    }

    @Step("Нажать на кнопку Prompt и ввести текст: '{text}'")
    public AlertsPage sendPromptText(String text) {
        click(PROMPT_BUTTON);
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);
        alert.accept();
        return this;
    }

    @Step("Получить результат Confirm")
    public String getConfirmResult() {
        return getText(CONFIRM_RESULT);
    }

    @Step("Получить результат Prompt")
    public String getPromptResult() {
        return getText(PROMPT_RESULT);
    }

    @Step("Проверить, что результат Confirm содержит 'Cancel'")
    public boolean isConfirmCancelled() {
        return getConfirmResult().toLowerCase().contains("cancel");
    }
}

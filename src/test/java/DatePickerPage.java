
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.time.LocalDate;
import java.util.List;
import java.time.format.DateTimeFormatter;

public class DatePickerPage extends BasePage {

    private final By DATE_PICKER_INPUT = By.id("datePickerMonthYearInput");
    private final By DATE_PICKER_MONTH = By.cssSelector(".react-datepicker__month-select");
    private final By DATE_PICKER_YEAR = By.cssSelector(".react-datepicker__year-select");
    private final By DATE_PICKER_DAY = By.cssSelector(".react-datepicker__day");
    private final String DAY_VALUE = "//div[contains(@class, 'react-datepicker__day')][text()='%d']";

    private final By DATE_TIME_PICKER_INPUT = By.id("dateAndTimePickerInput");
    private final By DATE_TIME_MONTH = By.cssSelector(".react-datepicker__month-read-view");
    private final By DATE_TIME_YEAR = By.cssSelector(".react-datepicker__year-read-view");
    private final By TIME_VALUE = By.xpath("//li[contains(@class, 'react-datepicker__time-list-item')]");

    public DatePickerPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу Date Picker")
    public DatePickerPage open() {
        driver.get("https://demoqa.com/date-picker");
        return this;
    }

    @Step("Выбрать дату: {date}")
    public DatePickerPage selectDate(LocalDate date) {

        click(DATE_PICKER_INPUT);

        click(DATE_PICKER_MONTH);
        By monthOption = By.xpath("//option[@value='" + (date.getMonthValue() - 1) + "']");
        click(monthOption);

        click(DATE_PICKER_YEAR);
        By yearOption = By.xpath("//option[@value='" + date.getYear() + "']");
        click(yearOption);

        List<WebElement> days = driver.findElements(DATE_PICKER_DAY);
        for (WebElement day : days) {
            if (day.getText().equals(String.valueOf(date.getDayOfMonth())) &&
                    !day.getAttribute("class").contains("react-datepicker__day--outside-month")) {
                day.click();
                break;
            }
        }

        return this;
    }

    @Step("Получить выбранную дату")
    public LocalDate getSelectedDate() {
        String dateString = getAttribute(DATE_PICKER_INPUT, "value");
        return LocalDate.parse(dateString, DateTimeFormatter.ofPattern("MM/dd/yyyy"));
    }

    @Step("Выбрать дату и время: {dateTime}")
    public DatePickerPage selectDateTime(LocalDate date, String time) {

        click(DATE_TIME_PICKER_INPUT);

        click(DATE_TIME_MONTH);
        By monthOption = By.xpath("//div[contains(@class, 'react-datepicker__month-option')]" +
                "[text()='" + date.getMonth().name().charAt(0) +
                date.getMonth().name().substring(1).toLowerCase() + "']");
        click(monthOption);

        click(DATE_TIME_YEAR);
        By yearOption = By.xpath("//div[contains(@class, 'react-datepicker__year-option')]" +
                "[text()='" + date.getYear() + "']");
        click(yearOption);

        By dayLocator = By.xpath("//div[contains(@class, 'react-datepicker__day')]" +
                "[not(contains(@class, 'react-datepicker__day--outside-month'))]" +
                "[text()='" + date.getDayOfMonth() + "']");
        click(dayLocator);

        By timeLocator = By.xpath("//li[contains(@class, 'react-datepicker__time-list-item')]" +
                "[text()='" + time + "']");
        scrollToElement(timeLocator);
        click(timeLocator);

        return this;
    }

    @Step("Проверить, что выбранная дата соответствует ожидаемой")
    public boolean isDateSelected(LocalDate expectedDate) {
        return getSelectedDate().equals(expectedDate);
    }
}
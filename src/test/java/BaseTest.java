import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.time.Duration;

    public abstract class BaseTest {
        protected WebDriver driver;

        @Parameters({"browser", "headless"})
        @BeforeMethod(alwaysRun = true)
        public void setUp(@Optional("chrome") String browser,
                          @Optional("false") String headless) {

            driver = createDriver(browser, Boolean.parseBoolean(headless));

            driver.manage().window().maximize();

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

            driver.get("https://demoqa.com");
        }

        private WebDriver createDriver(String browser, boolean headless) {
            switch (browser.toLowerCase()) {
                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    if (headless) {
                        firefoxOptions.addArguments("-headless");
                    }
                    return new FirefoxDriver(firefoxOptions);

                case "edge":
                    WebDriverManager.edgedriver().setup();
                    EdgeOptions edgeOptions = new EdgeOptions();
                    if (headless) {
                        edgeOptions.addArguments("--headless=new");
                    }
                    return new EdgeDriver(edgeOptions);

                case "chrome":
                default:
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions chromeOptions = new ChromeOptions();
                    if (headless) {
                        chromeOptions.addArguments("--headless=new");
                    }
                    chromeOptions.addArguments("--no-sandbox");
                    chromeOptions.addArguments("--disable-dev-shm-usage");
                    chromeOptions.addArguments("--disable-gpu");
                    chromeOptions.addArguments("--window-size=1920,1080");
                    return new ChromeDriver(chromeOptions);
            }
        }

        @AfterMethod(alwaysRun = true)
        public void tearDown(ITestResult result) {
            if (driver != null) {
                if (!result.isSuccess()) {
                    AllureAttachments.screenshot(driver,
                            "Скриншот при падении: " + result.getName());
                    AllureAttachments.pageSource(driver,
                            "Page source при падении: " + result.getName());
                    AllureAttachments.browserLogs(driver,
                            "Browser logs: " + result.getName());
                }
                driver.quit();
            }
        }
    }
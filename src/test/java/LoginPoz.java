import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPoz {
    @Test
    public void LoginPoz1() {
        WebDriver driver = new ChromeDriver();
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\user\\Downloads\\chromedriver-win64\\chromedriver-win64");
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
        driver.findElement(By.xpath("//*[@id=\"login_button_container\"]/div/form/div[1]")).sendKeys("standard_user");
        driver.findElement(By.xpath("//*[@id=\"login_button_container\"]/div/form/div[2]")).sendKeys("secret_sauce");
        driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
        boolean IsPoz = driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a")).isDisplayed();
        Assert.assertTrue(IsPoz);
        driver.quit();

    }
}

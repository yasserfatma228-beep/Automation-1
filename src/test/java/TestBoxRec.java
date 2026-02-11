import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestBoxRec {
    WebDriver driver;
    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://www.selenium.dev/selenium/web/dynamic.html");
    }
    @Test
    public void testImplicit() {
        driver.findElement(By.xpath("//*[@id=\"adder\"]")).click();
        driver.findElement(By.xpath("//*[@id=\"reveal\"]")).click();
    }

    @Test
    public void testRec() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"adder\"]"))).click();
    }

    @Test
    public void testBox() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"reveal\"]"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id=\"revealed\"]"))).sendKeys("Fatma");
    }


    @AfterMethod
    public void tearDown() {
      //  driver.quit();
    }

}

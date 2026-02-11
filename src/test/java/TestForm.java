import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestForm {
    @Test
    public void test()
    {
        WebDriver driver = new ChromeDriver();
        driver.navigate().to("https://www.selenium.dev/selenium/web/web-form.html");

        WebElement textElement= driver.findElement(By.xpath("//*[@id=\"my-text-id\"]"));
        Assert.assertTrue(textElement.isDisplayed());
        textElement.sendKeys("Fatma");
        WebElement passElement= driver.findElement((By.xpath("/html/body/main/div/form/div/div[1]/label[2]/input")));
        Assert.assertTrue(passElement.isDisplayed());
        passElement.sendKeys("Tweety");
        WebElement areaElement= driver.findElement(By.xpath("/html/body/main/div/form/div/div[1]/label[3]/textarea"));
        Assert.assertTrue(areaElement.isDisplayed());
        areaElement.sendKeys("1234");
        WebElement disapledElement= driver.findElement(By.xpath("/html/body/main/div/form/div/div[1]/label[4]/input"));
        Assert.assertFalse(disapledElement.isEnabled());
        WebElement readOnlyElement= driver.findElement(By.xpath("/html/body/main/div/form/div/div[1]/label[5]/input"));
        Assert.assertFalse(readOnlyElement.isSelected());
        WebElement dropElement=driver.findElement(By.xpath("/html/body/main/div/form/div/div[2]/label[1]/select"));
       dropElement.click();
        WebElement dropDatalistElement=driver.findElement(By.xpath("/html/body/main/div/form/div/div[2]/label[2]/input"));

    }
}

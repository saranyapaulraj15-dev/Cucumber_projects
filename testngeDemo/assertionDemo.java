package testngeDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class assertionDemo {

    @Test
    public void page()
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        WebElement element = driver.findElement(By.xpath("//button[text()='START']"));
        String text=element.getText();
        System.out.println(text);
        Assert.assertEquals(text,"START");

    }

}

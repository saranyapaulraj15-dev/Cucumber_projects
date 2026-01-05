package pomPackage;

import basePackage.baseClass1;
import com.google.common.io.Files;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class flipkartFrontPage extends baseClass1 {

public By taskbar=By.xpath("//div[@class='zj_MPn k917Wb']");
public By searchbar=By.name("q");

    public By product1= By.xpath("//div[text()='MOTOROLA']");
    public By brand=By.xpath("//div[@class='nZIRY7']");
    public By addToCart=By.xpath("//button[text()='Add to cart']");
    public By increment=By.xpath("//button[text()='+']");
    public By picture=By.xpath("//div[@class='lG8ovY']");
    public By buyNow=By.xpath("//button[text()='Buy Now']");
public  void printTaskbar()
{
    List<WebElement> list = driver.findElements(taskbar);
    for(WebElement l : list)
    {
        System.out.println(l.getText());

    }
}
public void searchBar()
{
    WebElement search = driver.findElement(searchbar);
    search.sendKeys("Mobile 5g", Keys.ENTER);

}

    public void productMotorola()
    {
        WebElement apple = driver.findElement(product1);
        apple.click();
    }


    public void clickProduct()
    {
        WebElement productClick = driver.findElement(brand);
        productClick.click();
    }
    public void clickAddToCart() throws InterruptedException {
        windowHandleMethod(1);
//        jsScrollPixel(3000);
        Thread.sleep(2000);
        WebElement atc = driver.findElement(addToCart);
       jsScroll(atc);
        atc.click();
    }
    public void clickincrementButton() throws InterruptedException {
        WebElement increse = driver.findElement(increment);
        jsScroll(increse);
        increse.click();
        Thread.sleep(2000);
    }
    public void takeAscreenShot() throws IOException, InterruptedException {
        WebElement screenshotDetails = driver.findElement(picture);

        java.io.File screenshotAs2 = screenshotDetails.getScreenshotAs(OutputType.FILE);

        java.io.File path2=new File("C:\\Users\\Admin\\IdeaProjects\\untitled\\target\\images\\pricedetails.png");

        Files.copy(screenshotAs2,path2);
    }
    public void goBack() throws InterruptedException {
        driver.navigate().back();
        driver.navigate().refresh();
        Thread.sleep(2000);

    }
    public void clickBuyNowButton()
    {
        WebElement buy = driver.findElement(buyNow);
        jsScroll(buy);
        buy.click();
    }

}

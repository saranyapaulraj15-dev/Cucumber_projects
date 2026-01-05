package basePackage;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;


public class baseClass1 {

    public  static WebDriver driver;

    public static void launch1()
    {

        driver=new ChromeDriver();
    }
    public static void urlCalling1(String url)
    {
        driver.get(url);

    }
    public static void maximize1(){

        driver.manage().window().maximize();
    }
    public static void implicity1(){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    public static void screenshot(String img) throws IOException {
        TakesScreenshot ss=(TakesScreenshot)driver;
        File screenshotAs = ss.getScreenshotAs(OutputType.FILE);
        File path= new File("C:\\Users\\Admin\\IdeaProjects\\untitled\\target\\images"+img+".png");
        FileUtils.copyFile(screenshotAs,path);
    }
    public  static void jsScroll(WebElement scroll)
    {

        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("arguments[0].scrollIntoView()",scroll);

    }

    public static void selectByValue1(WebElement ss, String value){

        Select select=new Select(ss);
        select.selectByValue(value);
    }
    public static void selectByIndex1(WebElement element, int index) {
        Select select = new Select(element);
        select.selectByIndex(index);
    }
    public  static void selectByVisibleText1(WebElement vt, String value2)
    {
        Select select = new Select(vt);
        select.selectByVisibleText(value2);

    }
    public  static void selectByContainText(WebElement ct, String va)
    {
        Select select = new Select(ct);
        select.selectByVisibleText(va);

    }
    public static void windowHandleMethod(int index1)
    {
        Set<String> windows = driver.getWindowHandles();
        List<String> windowList = new ArrayList<>(windows);

        driver.switchTo().window(windowList.get(index1));

    }

    public static void mouseHover(WebDriver driver, WebElement element) {
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }
    public static void clickByActions(WebDriver driver, WebElement element) {
        Actions actions = new Actions(driver);
        actions.click(element).perform();
    }
    public static void rightClick(WebDriver driver, WebElement element) {
        Actions actions = new Actions(driver);
        actions.contextClick(element).perform();
    }
    public static void doubleClick(WebDriver driver, WebElement element) {
        Actions actions = new Actions(driver);
        actions.doubleClick(element).perform();
    }
    public static void dragAndDrop(WebDriver driver, WebElement source, WebElement target) {
        Actions actions = new Actions(driver);
        actions.dragAndDrop(source, target).perform();
    }
    public static void scrollToElement(WebDriver driver, WebElement element) {
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }
    public static void acceptAlert(WebDriver driver) {
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }
    public static void dismissAlert(WebDriver driver) {
        Alert alert = driver.switchTo().alert();
        alert.dismiss();
    }
    public static void sendKeysToAlert(WebDriver driver, String text) {
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(text);
        alert.accept();
    }

    public  static void jsScrollPixel(int pxl) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0," + pxl + ")");


    }


    public static void quit() throws InterruptedException {
        Thread.sleep(2000);
        driver.quit();
    }
}

package tests;

import Pages.homePage;
import Pages.loginPage;
import base.baseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import utilities.screenShotUtility;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;

public class flipKartTest extends baseClass {
    @Test(priority = 1)
    public void flipkartTest() throws InterruptedException {

        loginPage login = new loginPage(driver);
        homePage home = new homePage(driver);

        // Search product
        login.searchProduct("samsung 5g mobile");

        Thread.sleep(3000);

        // Click first product
        home.clickFirstProduct();

        // Switch to new window
        Set<String> windows = driver.getWindowHandles();
        ArrayList<String> tabs = new ArrayList<>(windows);
        driver.switchTo().window(tabs.get(1));

        System.out.println("Product page opened successfully");
    }


      @Test(priority = 2)
        public void takeScreenshotTest() {

            screenShotUtility.takeScreenshot(driver, "mobile_phone");

            System.out.println("Screenshot captured successfully");
        }
    @Test(priority = 3)
    public void scrollThePage() {

        WebElement addCart = driver.findElement(
                By.xpath("//button[@class='dSM5Ub ugg2XR IUmgrZ']")
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", addCart);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(addCart));
        addCart.click();
    }

    }




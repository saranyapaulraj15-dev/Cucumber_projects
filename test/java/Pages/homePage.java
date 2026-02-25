package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class homePage {
    WebDriver driver;

    public homePage(WebDriver driver) {
        this.driver = driver;
    }

    By firstProduct = By.xpath("//div[text()='Samsung Galaxy F06 5G (Lit Violet, 64 GB)']");

    public void clickFirstProduct() {
        driver.findElement(firstProduct).click();
    }
}

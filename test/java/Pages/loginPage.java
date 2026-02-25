package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


    public class loginPage {

        WebDriver driver;

        public loginPage(WebDriver driver)
        {
            this.driver = driver;
        }
        By searchBox = By.name("q");
        public void searchProduct(String product) {
            driver.findElement(searchBox).sendKeys(product);
            driver.findElement(searchBox).submit();
        }

    }

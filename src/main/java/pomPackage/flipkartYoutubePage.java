package pomPackage;

import basePackage.baseClass1;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class flipkartYoutubePage extends baseClass1 {

    public By tag=By.xpath("//span[text()='✕']");
    public By address=By.xpath("//div[@class='fzswol']");
    public By youtube=By.xpath("//a[@aria-label='YouTube']");
    public By video=By.id("thumbnail");
    public By mute=By.xpath("//button[@aria-label='Mute' or contains(@aria-label,'Mute')]");
    public By timeSet=By.xpath("//span[@class='ytp-time-duration']");
    public By subscribe=By.xpath("//button[@aria-label='Subscribe']");
    public By signIn=By.xpath("//a[@aria-label='Sign in']");
    public By email=By.id("identifierId");
    public By instragram=By.xpath("//a[normalize-space(text())='instagram.com/flipkart']");
    public void closeTag()
    {
        WebElement element = driver.findElement(tag);
        element.click();

    }
    public void printAddress() throws InterruptedException {
        WebElement element = driver.findElement(address);
        Thread.sleep(2000);
        String text=element.getText();
        System.out.println(text);
    }
    public void clickYoutubeIcon()
    {
        WebElement yt = driver.findElement(youtube);
        yt.click();

    }
    public void clickTheVideo()
    {
        WebElement firstVideo = driver.findElement(video);
        firstVideo.click();
    }
    public void clickMute() throws InterruptedException {
        WebElement muteButton = driver.findElement(mute);
        muteButton.click();

    }
    public void spiltTheTime() throws InterruptedException {
        WebElement duration = driver.findElement(timeSet);
        String timeText = duration.getText();
        System.out.println("Time = "+timeText);

        String[] time = timeText.split(":");
        System.out.println(time);
        int minute = Integer.parseInt(time[0]);
        int seconds = Integer.parseInt(time[1]);
        int totalMillis = (minute * 60 + seconds) * 1000;
        Thread.sleep(totalMillis);

    }
    public void goToFirstPage()
    {
        driver.navigate().back();
        driver.navigate().refresh();
    }
    public void clickSubscribe()
    {
        WebElement subsc = driver.findElement(subscribe);
        subsc.click();
    }
    public void clicklSignIn()
    {
        WebElement sign = driver.findElement(signIn);
        sign.click();

    }
    public void sendEmail() throws InterruptedException {
        WebElement emailId = driver.findElement(email);
        emailId.sendKeys("saranyaPaulraj15@gmail.com");
        Thread.sleep(500);
        driver.navigate().back();
    }
    public void clickInstaLink()
    {
        WebElement insta = driver.findElement(instragram);
        insta.click();

    }




}

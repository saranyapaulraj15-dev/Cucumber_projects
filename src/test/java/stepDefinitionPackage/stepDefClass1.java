package stepDefinitionPackage;

import basePackage.baseClass1;
import io.cucumber.java.en.*;
import pomPackage.flipkartFrontPage;
import pomPackage.flipkartYoutubePage;

import java.io.IOException;

public class stepDefClass1 extends baseClass1 {
    flipkartFrontPage test=new flipkartFrontPage();
    flipkartYoutubePage test1=new flipkartYoutubePage();
    @Then("Enter user url")
    public void enter_user_url() {
       
       urlCalling1("https://www.flipkart.com/");
    }

    @Then("print task bar")
    public void print_task_bar() {
    test.printTaskbar();
    }

    @Then("search the particular product")
    public void search_the_particular_product() {
        test.searchBar();
    }

    @Then("Click any two brands")
    public void click_any_two_brands() {
    test.productMotorola();
    }


    @Then("click the first Product")
    public void clickTheFirstProduct() {
        test.clickProduct();
    }

    @Then("click the add to cart button")
    public void clickTheAddToCartButton() throws InterruptedException {

        test.clickAddToCart();

    }

    @Then("click the increment button")
    public void clickTheIncrementButton() throws InterruptedException {
        test.clickincrementButton();

    }

    @And("Take screenshot the priceDetails")
    public void takeScreenshotThePriceDetails() throws InterruptedException, IOException {
        test.takeAscreenShot();

    }

    @Then("go to the previous page")
    public void goToThePreviousPage() throws InterruptedException {

        test.goBack();
    }

    @And("click the Buy Now button")
    public void clickTheBuyNowButton() throws InterruptedException {
        test.clickBuyNowButton();
        
    }

    @And("print the address")
    public void printTheAddress() throws InterruptedException {
        test1.closeTag();
        test1.printAddress();
        
    }

    @Then("Click the youTube button")
    public void clickTheYouTubeButton() {

        test1.clickYoutubeIcon();
    }

    @And("click the first Video")
    public void clickTheFirstVideo() {
        test1.clickTheVideo();
    }

    @Then("Mute the video")
    public void muteTheVideo() throws InterruptedException {
        test1.clickMute();
    }

    @And("Set the Timing based on running Time")
    public void setTheTimingBasedOnRunningTime() throws InterruptedException {
     test1.spiltTheTime();
    }

    @Then("go to back")
    public void goToBack() {
        test1.goToFirstPage();
    }

    @And("click the subscribe button")
    public void clickTheSubscribeButton() {
        test1.clickSubscribe();

    }
    @Then("click sign in button")
    public void clickSignInButton() {
        test1.clicklSignIn();
    }
    @And("Enter the Email Id then go back")
    public void enterTheEmailIdThenGoBack() throws InterruptedException {
        test1.sendEmail();
    }

    @And("Click the instagram link")
    public void clickTheInstagramLink() {
        test1.clickInstaLink();
    }



}

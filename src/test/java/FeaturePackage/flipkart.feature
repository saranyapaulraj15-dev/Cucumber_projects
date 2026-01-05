Feature: Testing Flipkart
@1
 Scenario: Testing the flipkart page
   Then Enter user url
    And print task bar
   Then search the particular product
   And Click any two brands
   Then click the first Product
   Then click the add to cart button
   Then click the increment button
   And Take screenshot the priceDetails
   Then go to the previous page
   And click the Buy Now button

   @2 @1
   Scenario: Testing the youtubePage
     Then Enter user url
     And print the address
     Then Click the youTube button
     And click the first Video
     Then Mute the video
     And Set the Timing based on running Time
     Then go to back
     And click the subscribe button
     Then click sign in button
     And Enter the Email Id then go back
     And Click the instagram link








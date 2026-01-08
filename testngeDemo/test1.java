package testngeDemo;

import org.testng.annotations.*;

@Test
public class test1 {
    @BeforeSuite
    public void login(){
        System.out.println("Login");

    }
   @BeforeTest
    public void enterName()
    {
        System.out.println("Enter the name");
    }
    public void enterName1()
    {
        System.out.println("saranya");
    }
    @AfterMethod
    public void enterPassword()
    {
        System.out.println("Enter the password");
    }
    @AfterSuite
    public void logout()
    {
        System.out.println("Logout");
    }

}

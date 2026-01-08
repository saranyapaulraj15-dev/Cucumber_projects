package testngeDemo;



import org.testng.annotations.Test;

public class demoDataProvider {

    @Test(dataProvider = "loginCredential",dataProviderClass =userCredentialProviders.class )

    public void login(String un,String pwd)
    {
        System.out.println("username is "+un);
        System.out.println("password is "+pwd);

    }
}

package testngeDemo;

import org.testng.annotations.DataProvider;

public class userCredentialProviders {

    @DataProvider
    public Object[][] loginCredential()
    {
        Object a[][]={{"saranya","saranya123"},{"saru","saru112"},{"meha","meha12"}};
        return a;
    }

    @DataProvider
    public Object[][] formCredential()
    {
        Object a[][]={{"saranya","saranya123"},{"saru","saru112"},{"meha","meha12"}};
        return a;
    }
}

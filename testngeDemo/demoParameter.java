package testngeDemo;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class demoParameter {


    @Test
    @Parameters({"userName","password"})
    public void login1( String un,String pwd)
    {
        System.out.println("UserName : "+un);
        System.out.println("Password : "+pwd);
    }

}

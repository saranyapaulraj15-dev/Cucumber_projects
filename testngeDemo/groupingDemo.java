package testngeDemo;

import org.testng.annotations.Test;

public class groupingDemo {

    @Test(groups = {"smoke","regression","all"})
    public void test1()
    {
        System.out.println("Test1 is running successfully");
    }

    @Test(groups = {"sanity","regression","all"})
    public void test2()
    {
        System.out.println("Test2 is running successfully");
    }

    @Test(groups = {"regression","all"})
    public void test3()
    {
        System.out.println("Test3 is running successfully");
    }

    @Test(groups = {"smoke","sanity","all"})
    public void test4()
    {
        System.out.println("Test4 is running successfully");
    }

    @Test(groups = {"smoke","all"})
    public void test5()
    {
        System.out.println("Test5 is running successfully");
    }

    @Test(groups = {"sanity","all"})
    public void test6()
    {
        System.out.println("Test6 is running successfully");
    }

}

package RunnerPackage;



import basePackage.baseClass1;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/java/FeaturePackage/flipkart.feature", glue="stepDefinitionPackage", tags = "@1", publish = true)
public class runnerClass1 extends baseClass1 {

    @BeforeClass
    public static void firstPage()
    {
        launch1();
        maximize1();
        implicity1();
    }

    @AfterClass
    public static void lastPage() throws InterruptedException {
        quit();

    }

}

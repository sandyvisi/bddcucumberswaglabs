package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
//this class connects cucumberwith testng
import io.cucumber.testng.CucumberOptions;
import org.testng.TestNGException;
//which connects cucumber execution

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"hooks","stepDefinitions"},
        plugin = {"pretty", "html:target/cucumber.html"},
        monochrome = true,
        dryRun = false
)



public class TestRunner extends AbstractTestNGCucumberTests  {

}

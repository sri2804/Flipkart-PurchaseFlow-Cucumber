package StepDefinitions;
import org.junit.runner.RunWith;
import io.cucumber.junit.*;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/Features", // path to your .feature files
    glue = {"StepDefinitions"},               // package containing step definitions
    
    monochrome = true,                        // cleaner console output
    dryRun = false                            // set to true to check mapping without running tests
)
public class TestRunner {
}

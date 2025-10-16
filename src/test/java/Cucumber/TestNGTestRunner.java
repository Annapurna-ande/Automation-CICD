package Cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
//cucumber->  TestNG, junit

@CucumberOptions(features="src/test/java/Cucumber",glue="rahulshettyacademy.stepDefination",
monochrome=true,tags="@ErrorValidation", plugin= {"html:target/Cucumber.html"})
public class TestNGTestRunner extends AbstractTestNGCucumberTests{ }

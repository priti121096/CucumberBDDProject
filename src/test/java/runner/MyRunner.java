package runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resources/features",
				 glue= {"step_defination","hooks"},
				 plugin= {"pretty","html:target\\cucumber-reports\\reports_html.html"})

public class MyRunner {

}

package com.automation.testrunner;

import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(
		    features = "src/test/resources/features",
		    glue = "com.automation",
		    plugin = {"pretty", "html:target/cucumber-report.html"}
		)
		public class TestRunner extends AbstractTestNGCucumberTests {
		}



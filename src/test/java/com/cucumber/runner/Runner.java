package com.cucumber.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="Features//SalesforceRandomscenario.feature",

               glue={"com.cucumber.steps"},
               tags="@Features",
              
              plugin={"pretty","html:target/cucumber-reports/cucumber.html",
              "json:target/cucumber-reports/cucumber.json"})

public class Runner {

}



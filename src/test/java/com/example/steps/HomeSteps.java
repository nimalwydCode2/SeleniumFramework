package com.example.steps;

import com.example.driver.DriverFactory;
import com.example.pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

public class HomeSteps {
    private WebDriver driver = DriverFactory.getDriver();
    private HomePage home = new HomePage(driver);

    @Given("^I open the homepage$")
    public void i_open_homepage() {
        home.goTo("https://www.google.com");
    }

    @When("^I search for (.*)$")
    public void i_search_for(String term) {
        home.search(term);
    }
}

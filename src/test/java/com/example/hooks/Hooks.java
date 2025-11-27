package com.example.hooks;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.example.driver.DriverFactory;
import com.example.utils.ExtentManager;
import com.example.utils.Helper;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

public class Hooks {
    private static final Logger logger = LogManager.getLogger(Hooks.class);
    private static ExtentReports extent = ExtentManager.getExtentReports();
    private static ThreadLocal<ExtentTest> tlTest = new ThreadLocal<>();

    @Before
    public void beforeScenario(Scenario scenario) {
        logger.info("Starting scenario: " + scenario.getName());
        ExtentTest test = extent.createTest(scenario.getName());
        tlTest.set(test);
    }

    @After
    public void afterScenario(Scenario scenario) {
        WebDriver driver = null;
        try {
            driver = DriverFactory.getDriver();
            if (scenario.isFailed()) {
                String path = Helper.takeScreenshot(driver, scenario.getName().replaceAll("[^a-zA-Z0-9-_\.]", "_"));
                tlTest.get().fail("Scenario failed - screenshot attached: " + path);
            } else {
                tlTest.get().pass("Scenario passed");
            }
        } catch (Exception e) {
            logger.error("Error in afterScenario", e);
        } finally {
            DriverFactory.quitDriver();
            extent.flush();
        }
    }
}

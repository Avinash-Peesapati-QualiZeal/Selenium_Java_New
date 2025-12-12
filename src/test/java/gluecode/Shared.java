package gluecode;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import utils.Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.time.Duration;

public class Shared {
    public WebDriver driver;
    public FluentWait<WebDriver> wait;
    public Utils utils;
    public Scenario scenario;
    public Properties config;

    @Before
    public void setUp(Scenario scenario) throws IOException {
        this.scenario = scenario;
        config = new Properties();
        config.load(new FileInputStream("src/test/resources/config.properties"));

        String browser = config.getProperty("browser");
        if ("chrome".equalsIgnoreCase(browser)) {
            driver = new ChromeDriver();
        } else if ("firefox".equalsIgnoreCase(browser)) {
            driver = new FirefoxDriver();
        } else if ("edge".equalsIgnoreCase(browser)) {
            driver = new EdgeDriver();
        } else {
            throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofSeconds(5));
        utils = new Utils(driver);
    }

    @BeforeStep
    public void logBeforeStep() {
        scenario.log("Before step: " + scenario.getName());
    }

    @AfterStep
    public void logAfterStep() {
        scenario.log("After step: " + scenario.getName());
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
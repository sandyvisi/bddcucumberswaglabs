package hooks;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import utils.DriverManager;

import java.time.Duration;
public class Hooks {

        @Before
        public void launchBrowser() {

            DriverManager.setDriver();

            DriverManager.getDriver()
                    .get("https://www.saucedemo.com/");

            DriverManager.getDriver()
                    .manage().window().maximize();

            DriverManager.getDriver()
                    .manage().timeouts()
                    .pageLoadTimeout(Duration.ofSeconds(30));
        }

        @After
        public void closeBrowser() {

            DriverManager.quitDriver();
        }
    }



package utils;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

    public static WebDriver getDriver(String browser) {

        try {
            String execution = ConfigReader.getProperty("execution");
            String gridUrl = ConfigReader.getProperty("gridUrl");

            WebDriver driver;

            // ✅ GRID EXECUTION
            if (execution.equalsIgnoreCase("grid")) {

                if (browser.equalsIgnoreCase("chrome")) {

                    ChromeOptions options = new ChromeOptions();
                    options.addArguments("--start-maximized");

                    driver = new RemoteWebDriver(
                            new URL(gridUrl), options);

                } else if (browser.equalsIgnoreCase("edge")) {

                    EdgeOptions options = new EdgeOptions();
                    options.addArguments("--width=1920");
                    options.addArguments("--height=1080");

                    driver = new RemoteWebDriver(
                            new URL(gridUrl), options);

                } else {
                    throw new RuntimeException("Unsupported browser: " + browser);
                }
            }

            // ✅ LOCAL EXECUTION
            else if (execution.equalsIgnoreCase("local")) {

                if (browser.equalsIgnoreCase("chrome")) {

                    WebDriverManager.chromedriver().setup();

                    ChromeOptions options = new ChromeOptions();
                    options.addArguments("--start-maximized");

                    driver = new ChromeDriver(options);

                } else if (browser.equalsIgnoreCase("edge")) {

                    WebDriverManager.firefoxdriver().setup();

                   EdgeOptions options = new EdgeOptions();

                    driver = new EdgeDriver(options);

                } else {
                    throw new RuntimeException("Unsupported browser: " + browser);
                }

            } else {
                throw new RuntimeException("Invalid execution type: " + execution);
            }

            return driver;

        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize WebDriver", e);
        }
    }
}

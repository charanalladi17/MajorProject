package pages;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

public class BusinessPage {

    @FindBy(xpath = "//div[@role='navigation']//ul//li//a[contains(.,'For Businesses')]")
    private WebElement forBusinessLink;

    public BusinessPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void goToBusiness(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOf(forBusinessLink));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", forBusinessLink);
    }
}
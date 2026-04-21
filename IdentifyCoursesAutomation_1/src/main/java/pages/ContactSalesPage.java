package pages;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

import utils.ExcelUtil;
import utils.ScreenshotUtil;

public class ContactSalesPage {

    @FindBy(xpath = "//span[normalize-space()='Contact sales']")
    private WebElement contactSalesBtn;

    @FindBy(id = "FirstName")
    private WebElement firstName;

    @FindBy(id = "LastName")
    private WebElement lastName;

    @FindBy(id = "Email")
    private WebElement email;

    @FindBy(id = "Country")
    private WebElement country;

    @FindBy(xpath = "//button[@type='submit' and text()='Submit']")
    private WebElement submitBtn;

    @FindBy(id = "ValidMsgEmail")
    private WebElement emailErrorMsg;

    public ContactSalesPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void fillFormAndValidate(WebDriver driver) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(contactSalesBtn)).click();

        String fName = ExcelUtil.getCellData(0, 1, 0);
        String lName = ExcelUtil.getCellData(0, 1, 1);
        String emailValue = ExcelUtil.getCellData(0, 1, 2);

        firstName.sendKeys(fName);
        lastName.sendKeys(lName);
        email.sendKeys(emailValue);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", country);

        wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();
        wait.until(ExpectedConditions.visibilityOf(emailErrorMsg));

        System.out.println("Error Message: " + emailErrorMsg.getText());

        ScreenshotUtil.captureScreenshot(driver, "ContactSales_ErrorMessage");
    }
}


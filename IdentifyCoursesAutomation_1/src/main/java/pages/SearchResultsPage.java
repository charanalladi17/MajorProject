package pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

public class SearchResultsPage {

    @FindBy(xpath = "//div[@class='cds-ProductCard-content']//a")
    private List<WebElement> courses;

    @FindBy(xpath = "//div[@class='cds-ProductCard-footer']//span[@class='css-4s48ix']")
    private List<WebElement> ratings;

    @FindBy(xpath = "//div[@class='cds-ProductCard-footer']//p[@class='css-vac8rf']")
    private List<WebElement> durations;

    @FindBy(xpath = "//button[@data-testid='filter-dropdown-language']")
    private WebElement languageFilter;

    @FindBy(xpath = "//div[@class='cds-checkboxAndRadio-labelText']")
    private List<WebElement> languages;

    @FindBy(xpath = "//button[@data-testid='filter-view-button']")
    private WebElement viewButton;

    public SearchResultsPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void extractCourses() {
        for (int i = 0; i < 2 && i < courses.size(); i++) {
            System.out.println("Course: " + courses.get(i).getText());
            System.out.println("Rating: " + ratings.get(i).getText());
            System.out.println("Duration: " + durations.get(i).getText());
        }
    }

    public void applyLanguageFilter(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(languageFilter)).click();
        wait.until(ExpectedConditions.visibilityOfAllElements(languages));

        for (WebElement lang : languages) {
            String name = lang.findElement(By.xpath(".//span[1]")).getText();
            String count = lang.findElement(By.xpath(".//span[@class='css-s63saa']")).getText();
            System.out.println("Language: " + name + " | Courses: " + count);
        }

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", viewButton);

        ((JavascriptExecutor) driver)
                .executeScript("window.scrollTo(0,0);");
    }
}
package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.SearchResultsPage;
import pages.BusinessPage;
import pages.ContactSalesPage;

public class CourseAutomationTest extends BaseTest {

    @Test
    public void automateCourseraContactSalesFlow() {

        test.info("Starting Coursera Contact Sales automation flow");

        // 1. Search Web Development courses
        HomePage homePage = new HomePage(driver);
        homePage.searchWebDevelopment(driver);
        test.pass("Searched for Web Development courses");

        // 2. Extract courses & apply language filter
        SearchResultsPage resultsPage = new SearchResultsPage(driver);
        resultsPage.extractCourses();
        test.pass("Extracted course names");

        resultsPage.applyLanguageFilter(driver);
        test.pass("Applied language filter");

        // 3. Navigate to For Business page
        BusinessPage businessPage = new BusinessPage(driver);
        businessPage.goToBusiness(driver);
        test.pass("Navigated to Coursera for Business");

        // 4. Validate Contact Sales page & submit form
        ContactSalesPage contactSalesPage = new ContactSalesPage(driver);
        contactSalesPage.fillFormAndValidate(driver);
        test.pass("Contact Sales form validated successfully");
    }
}

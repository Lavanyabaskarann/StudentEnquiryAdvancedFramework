package tests;

import org.openqa.selenium.By; // Added this missing import
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.ExcelUtils;

public class ContactFormTest extends BaseTest {

    @DataProvider(name = "enquiryData")
    public Object[][] getData() {
        // Ensure the file name matches your folder: enquiry_data.xlsx
        String path = "src/test/resources/testdata/Sheet1.xlsx";
        return ExcelUtils.getTestData(path, "Sheet1");
    }

    @Test(dataProvider = "enquiryData")
    public void testSubmitEnquiry(String firstName, String lastName, String email, String message, String type) {
        log.info("Testing " + type + " case for: " + email);

        getDriver().findElement(By.name("first_name")).sendKeys(firstName);
        getDriver().findElement(By.name("last_name")).sendKeys(lastName);
        getDriver().findElement(By.name("email")).sendKeys(email);
        getDriver().findElement(By.name("message")).sendKeys(message);
        getDriver().findElement(By.xpath("//input[@type='submit']")).click();

        // Verification logic based on the 'type' column in your Excel
        if (type.equalsIgnoreCase("valid")) {
            String successMsg = getDriver().findElement(By.xpath("//h1")).getText();
            Assert.assertEquals(successMsg, "Thank You for your Message!");
        } else {
            String bodyText = getDriver().findElement(By.tagName("body")).getText();
            Assert.assertTrue(bodyText.contains("Error"), "Negative test failed: Error message not found!");
        }
    }
}
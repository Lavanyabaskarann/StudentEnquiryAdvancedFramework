package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Contactpage {

    WebDriver driver;

    // Constructor
    public Contactpage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By firstName = By.name("first_name");
    By lastName = By.name("last_name");
    By email = By.name("email");
    By message = By.name("message");
    By submitBtn = By.xpath("//input[@type='submit']");
    By resetBtn = By.xpath("//input[@type='reset']");

    // Actions
    public void enterFirstName(String fn) {
        driver.findElement(firstName).sendKeys(fn);
    }

    public void enterLastName(String ln) {
        driver.findElement(lastName).sendKeys(ln);
    }

    public void enterEmail(String em) {
        driver.findElement(email).sendKeys(em);
    }

    public void enterMessage(String msg) {
        driver.findElement(message).sendKeys(msg);
    }

    public void clickSubmit() {
        driver.findElement(submitBtn).click();
    }

    public void clickReset() {
        driver.findElement(resetBtn).click();
    }

    // Combined method (easy use)
    public void enterDetails(String fn, String ln, String em, String msg) {
        enterFirstName(fn);
        enterLastName(ln);
        enterEmail(em);
        enterMessage(msg);
    }

    // Validation
    public String getPageText() {
        return driver.getPageSource();
    }

    public String getFirstNameValue() {
        return driver.findElement(firstName).getAttribute("value");
    }
}
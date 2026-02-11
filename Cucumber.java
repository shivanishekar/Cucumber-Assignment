// 1. Write a feature file and step definition for the given site : https://www.qa-practice.com/elements/input/simple Requirement is given below the textfield.
// Feature file 
/*Feature: Simple Input Field Validation

  Scenario: Verify error message when input field is empty
    Given User is on the Simple Input page
    When User clicks on Submit button without entering text
    Then User should see the required field error message

  Scenario: Verify successful submission with valid input
    Given User is on the Simple Input page
    When User enters "Shivani" in the input field
    And User clicks on Submit button
    Then User should see the entered value displayed */

// Step definition 
package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.*;
import org.junit.Assert;

public class SimpleInputSteps {

    WebDriver driver;

    @Given("User is on the Simple Input page")
    public void user_is_on_the_simple_input_page() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.qa-practice.com/elements/input/simple");
    }

    @When("User clicks on Submit button without entering text")
    public void user_clicks_on_submit_button_without_entering_text() {
        driver.findElement(By.id("submit-id-submit")).click();
    }

    @Then("User should see the required field error message")
    public void user_should_see_the_required_field_error_message() {
        String errorMessage = driver.findElement(By.className("invalid-feedback")).getText();
        System.out.println("Error Message: " + errorMessage);
        Assert.assertTrue(errorMessage.contains("This field is required"));
        driver.quit();
    }

    @When("User enters {string} in the input field")
    public void user_enters_in_the_input_field(String text) {
        driver.findElement(By.id("id_text_string")).sendKeys(text);
    }

    @When("User clicks on Submit button")
    public void user_clicks_on_submit_button() {
        driver.findElement(By.id("submit-id-submit")).click();
    }

    @Then("User should see the entered value displayed")
    public void user_should_see_the_entered_value_displayed() {
        String result = driver.findElement(By.tagName("h1")).getText();
        System.out.println("Displayed Value: " + result);
        Assert.assertEquals("Shivani", result);
        driver.quit();
    }
}


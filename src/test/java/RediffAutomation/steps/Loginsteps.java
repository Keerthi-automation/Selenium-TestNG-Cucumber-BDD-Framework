package RediffAutomation.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Loginsteps {
	
	@Given("user opens the browser")
	public void openBrowser() {
	System.out.println("Browser opened");
	}

	@When("user enters username and password")
	public void enterCredentials() {
	System.out.println("Credentials entered");
	}

	@Then("user should land on homepage")
	public void verifyHomePage() {
	System.out.println("Login successful");
	}

}
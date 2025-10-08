package steps2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginFacebook {

	WebDriver driver;

	@Given("the browser is launched")
	public void the_browser_is_launched() {
		System.setProperty("webdriver.edge.driver", "./resources/msedgedriver.exe");
		driver = new EdgeDriver();

	}

	@When("the user provides the correct email and pass")
	public void the_user_provides_the_correct_email_and_pass() {
		driver.get("https://www.facebook.com/");
		driver.findElement(By.name("email")).sendKeys("manisakumari1405@gmail.com");
		driver.findElement(By.id("pass")).sendKeys("Manisha123#");
	}

	@And("clicks on Login button")
	public void clicks_on_logibutton() {
		driver.findElement(By.tagName("login")).click();
	}

	@Then("the Facebook homepage should be displayed")
	public void the_Facebook_homepage_should_be_displayed() {
		System.out.println("Controller reached home page");
		driver.quit();
	}
}

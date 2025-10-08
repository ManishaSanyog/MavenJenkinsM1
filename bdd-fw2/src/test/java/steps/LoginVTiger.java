package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginVTiger {

	WebDriver driver;

	@Given("browser is opened")
	public void browser_is_opened() {
		
		driver = new ChromeDriver();

	}

	@When("manisha will enter un and password")
	public void manisha_will_enter_un_and_password() {
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.name("username")).sendKeys("Rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
	}

	@And("clicks on loginbtn")
	public void clicks_on_loginbtn() {
		driver.findElement(By.tagName("button")).click();
	}

	@Then("manisha should reach to homepage")
	public void manisha_should_reach_to_homepage() {
		System.out.println("Controller reached home page");
		driver.quit();
	}

}

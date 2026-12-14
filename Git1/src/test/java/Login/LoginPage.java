package Login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginPage {
	@Test

	public void passData() {

		String browser = System.getProperty("browser");
		System.out.println(browser);
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.redbus.in");
		driver.manage().window().maximize();

		//Actions act = new Actions(driver);

		
		  WebElement from = driver.findElement(By.id("srcinput"));
		  from.sendKeys("hyderabad");
		  
			
			  WebElement to = driver.findElement(By.id("destinput"));
			  to.sendKeys("Raipur");
	}
}

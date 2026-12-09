package utility_classes;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;

public class utility {
	
	public WebDriver driver=null;
	
	//launch the browser
	public void LaunchBrowser(String browser) {
		if (browser.equals("chrome")) {
			driver=new ChromeDriver();
		} else if (browser.equals("edge")) {
			driver=new EdgeDriver();
		} else {
			driver=new SafariDriver();
		}
	}
	
	//maximize the window
	public void Maximisewindow() {
		driver.manage().window().maximize();
	}
	
	//implicit wait
	public void ImplicitWait(long sec) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
	}
	
	//navigate to appln
	public void navigatetoURL(String url) {
		driver.get(url);
	}
	//fetch the title of webpage
	public String Gettileofwebpage() {
		return driver.getTitle();
	}
	
	//get all window Id
	public Set<String> getAllwindowids() {
		return driver.getWindowHandles();
	}
	
	//get parent window Id
		public String fetchParentWindowId() {
			return driver.getWindowHandle();
		}
		
		// switch to parent window
		public void switchtoparent() {
			driver.switchTo().defaultContent();
		}
	
	//switch to another window
	public void SwitchWindow(String windId) {
		driver.switchTo().window(windId);
	}
	
	//quit the browser
	public void quitBrowser() {
		driver.quit();
	}
	
	
	
	
}
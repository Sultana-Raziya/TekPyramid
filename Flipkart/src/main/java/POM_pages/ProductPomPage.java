package POM_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPomPage {

	//find a product 
	@FindBy(xpath = "//div[contains(text(),'Ai+ Pulse 2 (Purple, 64 GB)')]")
	private WebElement productName;
	
	@FindBy(xpath = "//div[text()='Buy now']")
	private WebElement Buynow;
	
	
	public ProductPomPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
		
	}

	public WebElement getProductName() {
		return productName;
	}


	public WebElement getBuynow() {
		return Buynow;
	}
	
	
	
}

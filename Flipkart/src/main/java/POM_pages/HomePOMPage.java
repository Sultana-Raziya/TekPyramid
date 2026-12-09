package POM_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePOMPage {

		//declare and find search
	@FindBy(name="q")
	private WebElement SearchTextflied;
	
	@FindBy(xpath = "//span[text()='✕']")
	private WebElement Cutcrossmark;

	//initalization - constructor
	public HomePOMPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	//utilize - getter 
	public WebElement getSearchTextflied() {
		return SearchTextflied;
	}

	public WebElement getCutcrossmark() {
		return Cutcrossmark;
	}
	
	
	
	
	
	
	
}

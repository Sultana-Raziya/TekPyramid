package Framework;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import POM_pages.HomePOMPage;
import POM_pages.ProductPomPage;
import utility_classes.utility;


public class BuyNow {
	
	@Test
	
	public void flipkart() throws InterruptedException, IOException
	{
		 //create  object util for utility_classes package's utilities named class
		utility util = new utility();
		
		util.LaunchBrowser("chrome");
		 
		util.Maximisewindow();
		
		util.ImplicitWait(10);
		
		util.navigatetoURL("https://www.flipkart.com/");
			
	
		//create object for passing value from HomePomppage with driver present in utility class so passed as argument
		HomePOMPage hPage= new HomePOMPage(util.driver);
		
		//cut cross mark
		hPage.getCutcrossmark().click();
		
		//send text in search
		WebElement search = hPage.getSearchTextflied();
		search.sendKeys("mobile");
		//search.sendKeys("mobile" + Keys.ENTER);// direct enter text and click enter
		
		
		//created object for actions class for keyboard actions and pass utilt driver object of utilitts class
		Actions act =new Actions(util.driver);
		act.moveToElement(search).keyDown(Keys.ENTER).keyUp(Keys.ENTER).build().perform();
				
		
		//selecting product
		 ProductPomPage prodpg = new ProductPomPage(util.driver);
		 prodpg.getProductName().click();
		 
		 //get window ids
		 Set<String> AllwindID = util.getAllwindowids();
		 
		  for (String windID :AllwindID) {
			   util.SwitchWindow(windID);
			    String title = util.Gettileofwebpage();
			   
			  Thread.sleep(5000);
			   WebElement buy =  prodpg.getBuynow();
			   if (title.contains("Ai+ Pulse 2 (64 GB Storage, 4 GB RAM)")) {
				   
				   //click on buynow
				   
				   buy.click();
				
			}
			
		}
		  
		  //for screenshot
		  Thread.sleep(3000);
		  
		  TakesScreenshot tss = (TakesScreenshot)util.driver;
		  
		  File src = tss.getScreenshotAs(OutputType.FILE);
		  
		  File destination = new File("./screenshot/qsp.png");
		  
		  FileUtils.copyFile(src, destination);
		  
		  util.switchtoparent();
		  
		  util.quitBrowser();
		  
		  
		  
		
	}
	
	


}

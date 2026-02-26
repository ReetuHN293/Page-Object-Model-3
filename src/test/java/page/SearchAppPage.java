package page;

import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Reporter;

public class SearchAppPage extends BasePageNew{



	public SearchAppPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy (xpath = "//input[@placeholder='Enter RFID']")
	private WebElement search;
	
	@FindBy (xpath = "//div[contains(text(),'preferences')]")
	private WebElement message;
	
	public void enterRFID(String RFID)
	{  
		waitForElementtobeClickable(driver, search);
		search.sendKeys(RFID);
	}
	
	public void searchRFID(String RFID)
	{
		WebElement searchTable= driver.findElement(By.xpath("//div[contains(@class,'content')]//following::table[contains(@id,'pr_id')]//tbody"));
		waitForVisibalityOfElement(driver, searchTable);
		waitForElementtobeClickable(driver, searchTable);
	    List<WebElement> rows= searchTable.findElements(By.tagName("tr"));
	    
	    for (int i = 0; i < rows.size(); i++) 
		{
			WebElement ele = driver.findElement(
					By.xpath("//div[contains(@class,'content')]//following::table[contains(@id,'pr_id')]//tbody/tr//div[text()= ' "+RFID+" ']"));
			
		
			String id = ele.toString();
			
			if (ele.getText().equals(RFID))
			{
				System.out.println(ele.getText());
				
				WebElement ele2 = driver
						.findElement(By.xpath("//div[contains(@class,'content')]//following::table[contains(@id,'pr_id')]//tbody/tr//div[text()= ' "+RFID+" ']//following::button[1]"));
				if (ele2.isDisplayed()) 
				{
					waitForElementtobeClickable(driver, ele2);
					ele2.click();		
					JavascriptExecutor js = (JavascriptExecutor) driver;
					js.executeScript("arguments[0].click();", ele2);
	
					WebElement view = driver
							.findElement(By.xpath("//div[contains(@class,'content')]//following::table[contains(@id,'pr_id')]//tbody/tr//div[text()= ' "+RFID+" ']//following::a//span[contains(text(),'View')]"));
					view.click();
					WebElement element = driver.findElement(
							By.xpath("//div//span[contains(text(),'PR')]"));
					String value = element.getText();
					Reporter.log(value+" matches with " + RFID);
					
					
	
				}
			}
				
			}
	}
	
	
	public void searchAndDisplayRFID(String rfid) {
	    
	        
	       
	        search.clear();
	        search.sendKeys(rfid);
	        search.sendKeys(Keys.ENTER); 

	        sleep();

	        WebElement messageElement = driver.findElement(By.xpath("//div[contains(text(),'We have')]"));
	        String messageText = messageElement.getText();
	        System.out.println("📢 Message: " + messageText + " in the search app");
	        Reporter.log("📢 Message: " + messageText + " in the search app");
	        
	        List<WebElement> rows = driver.findElements(By.xpath("//div[contains(@class,'content')]//following::table[contains(@id,'pr_id')]//tbody//tr")); 

	        boolean found = false;

	        for (WebElement row : rows) {
	            String rowText = row.getText();
	            System.out.println("🔍 Row: " + rowText);  
	            Reporter.log("🔍 Row: " + rowText);
	            if (rowText.contains(rfid)) {
	                System.out.println("✅ RFID found: " + rfid);
	                Reporter.log("✅ RFID found: " + rfid);
	                found = true;
	               
	            }
	        }

	        if (!found) {
	            System.out.println("❌ RFID not found in table: " + rfid);
	        }

	    
	        
	}

}

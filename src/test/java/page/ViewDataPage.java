package page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Reporter;

import junit.framework.Assert;

public class ViewDataPage extends HomePageForManager{

	public ViewDataPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
		
	@FindBy(xpath = "//div[contains(@class,'content')]//following::table[contains(@id,'pr_id')]")
	private WebElement table;
	
	
	
	
	public void dataTable(String PRid)
	{
		WebElement viewTable= driver.findElement(By.xpath("//div[contains(@class,'content')]//following::table[contains(@id,'pr_id')]//tbody"));
		waitForVisibalityOfElement(driver, viewTable);
		waitForElementtobeClickable(driver, viewTable);
	    List<WebElement> rows= viewTable.findElements(By.tagName("tr"));
	    
	    for (int i = 0; i < rows.size(); i++) 
		{
			WebElement ele = driver.findElement(
					By.xpath("//div[contains(@class,'content')]//following::table[contains(@id,'pr_id')]//tbody/tr//div[text()= ' "+PRid+" ']"));
			// List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
		
			String id = ele.toString();
			
			if (ele.getText().equals(PRid))
			{
				System.out.println(ele.getText());
				
				WebElement ele2 = driver
						.findElement(By.xpath("//div[contains(@class,'content')]//following::table[contains(@id,'pr_id')]//tbody/tr//div[text()= ' "+PRid+" ']//following::button[1]"));
				if (ele2.isDisplayed()) 
				{
					waitForElementtobeClickable(driver, ele2);
					ele2.click();		
					JavascriptExecutor js = (JavascriptExecutor) driver;
					js.executeScript("arguments[0].click();", ele2);
	
					WebElement view = driver
							.findElement(By.xpath("//div[contains(@class,'content')]//following::table[contains(@id,'pr_id')]//tbody/tr//div[text()= ' "+PRid+" ']//following::a//span[contains(text(),'View')]"));
					view.click();
					WebElement element = driver.findElement(
							By.xpath("//div//span[contains(text(),'PR')]"));
					String value = element.getText();
					Reporter.log(value+" matches with " + PRid);
	
				}
			}
				
			}
		}
	
	


	public void checkPRInTable(String PRid) {
	    
	    List<WebElement> allCells = driver.findElements(By.xpath("//div[contains(@class,'content')]//following::table[contains(@id,'pr_id')]//tbody/tr//div[text()= ' "+PRid+" ']"));

	    boolean found = false;

	    for (WebElement cell : allCells) {
	        if (cell.getText().trim().equals(PRid)) {
	            found = true;
	            break;
	        }
	    }

	    if (found) {
	        Reporter.log("✅ " + PRid + " is present in the table.", true);
	    } else {
	        String errorMessage = "❌ " + PRid + " is not submitted or not found in the table!";
	        Reporter.log(errorMessage, true);
	        Assert.fail(errorMessage);
	    }
	}

}
	


		

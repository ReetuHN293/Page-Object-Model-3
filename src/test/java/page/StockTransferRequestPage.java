package page;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class StockTransferRequestPage extends HomePageForManager 
{

	public StockTransferRequestPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy (xpath = "//span[contains(text(),'STR')]")
	private WebElement STRid;
	
//	@FindBy (xpath = "//p-dropdown[@id='47586']")
	@FindBy (xpath = "//p-dropdown//span[contains(text(),'Product')]")
	private WebElement product;
	
	@FindBy (xpath = "//input[@placeholder='Required Quantity']")
	private WebElement requiredQuantity;
	
	@FindBy (xpath ="//input[@placeholder='Required On']")
	private WebElement requiredOn;
	
	public String getSTRid()
	{
		return STRid.getText();
	}
	
	public void selectProduct(String productname)
	{
		product.click();
		//waitForVisibalityOfElement(driver, product);
		//waitForVisibalityOfElement(driver, list);

		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+productname+"']")).click();
		//sleep();
	}
	
	public void requiredQuantity(String quantity)
	{
	   requiredQuantity.sendKeys(quantity);
	}
	
	public void requiredOn(String date)
	{
		//requiredOn.click();
		
		waitForElementtobeClickable(driver, requiredOn);
		requiredOn.click();
		sleep();
		
		selectDate(date);
	}
}


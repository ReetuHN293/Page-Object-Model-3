package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class IssuancePageForStoreManager extends HomePageForManager
{

	public IssuancePageForStoreManager(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
   
	
	@FindBy (xpath = "//p-dropdown//span[contains(text(), 'Type of Issuance')]")
	private WebElement typeofIssuance;
	
//	@FindBy (xpath = "//p-dropdown[@id='47610']")
	@FindBy (xpath = "//p-dropdown//span[contains(text(),'Issuance Orders')]")
	private WebElement issuance;
	
//	@FindBy (xpath = "//p-dropdown[@id='47607']")
	@FindBy (xpath = "//p-dropdown//span[contains(text(),'Transfer Requests')]")
	private WebElement transfer;
	
	@FindBy (xpath = "//input[@placeholder='Dispatched Quantity']")
	private WebElement dispatchQuantity;
	
	public void selectTypeofIssuance(String issuancetype)
	{
		try {
			waitForVisibalityOfElement(driver, typeofIssuance);
		typeofIssuance.click();
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='" + issuancetype + "']")).click();

		}
		catch(Exception e)
		{
			waitForVisibalityOfElement(driver, typeofIssuance);
			typeofIssuance.click();
			driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='" + issuancetype + "']")).click();

		}
	}
	
	public void issuanceID(String id)
	{
		try {
			waitForVisibalityOfElement(driver, issuance);
		issuance.click();
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='" + id + "']")).click();
		}
		catch(Exception e)
		{
			waitForVisibalityOfElement(driver, issuance);
			issuance.click();
			driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='" + id + "']")).click();
			
		}
		
	}
	public void transferID(String id)
	{
		try {
			
		transfer.click();
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='" + id + "']")).click();
		}
		catch(Exception e)
		{
			transfer.click();
			driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='" + id + "']")).click();
			
		}
		
	}
	
	
	public void quantityDispatched(String quantity)
	{
		try {
		waitForVisibalityOfElement(driver, dispatchQuantity);
		waitForElementtobeClickable(driver, dispatchQuantity);
		dispatchQuantity.sendKeys(quantity);
		}
		catch(Exception e)
		{
			waitForVisibalityOfElement(driver, dispatchQuantity);
			waitForElementtobeClickable(driver, dispatchQuantity);
			dispatchQuantity.sendKeys(quantity);
		}
	}
	
	
}

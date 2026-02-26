package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AssetRequestByUserPage extends HomePageForUser {

	public AssetRequestByUserPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(id = "47641")
	private WebElement assetName;

	@FindBy(xpath = "//div[starts-with(@class,'p-dropdown-items-wrapper')]")
	private WebElement list;
	
	@FindBy(xpath = "//span[contains(text(),'ISR')]")
	private WebElement ISRid;
	
	@FindBy (xpath = "//input[@placeholder='Required Quantity']")
	private WebElement requiredQuantity;
	
	@FindBy (xpath = "//input[@placeholder='Required By']")
	private WebElement requiredBy;
	
	
	public String getISRid()
	{
		return ISRid.getText();
		
	}

	public void assetName(String assetname) throws InterruptedException {

		try {
		assetName.click();
		//waitForVisibalityOfElement(driver, list);

		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+assetname+"']")).click();
		}
		catch (Exception e)
		{
			assetName.click();
			//waitForVisibalityOfElement(driver, list);

			driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+assetname+"']")).click();
			
		}
	}

	public void requiredQuantity(String quantity)
	{
		   requiredQuantity.sendKeys(quantity);
	}
	
	public void requiredDate(String date)
	{
		sleep();
		waitForElementtobeClickable(driver, requiredBy);
		requiredBy.click();
		
		
		selectDate(date);
	}
}

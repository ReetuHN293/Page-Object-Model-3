package page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import org.testng.Reporter;

public class AssetOnboardingPage extends HomePageForStoreKeeperPage
{

	public AssetOnboardingPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	
	@FindBy (xpath = "//p-dropdown[@id='47807']")
	private WebElement purchaseReceiptNo;
	
	@FindBy (xpath = "//p-dropdown[@id='47911']")
	private WebElement product;
	
	@FindBy(xpath = "//input[contains(@placeholder,'RFID')]")
	private WebElement enterRFID;
	
	@FindBy(xpath = "//input[contains(@placeholder,'Serial No')]")
	private WebElement enterSerialNo;
	
	@FindBy (xpath = "//input[contains(@placeholder,'Aisle')]")
	private WebElement enterAisle;
	
	@FindBy (xpath = "//input[contains(@placeholder,'Shelf')]")
	private WebElement enterShelf;
	
	@FindBy(xpath = "//input[@placeholder='Quantity Received']")
	private WebElement quantityR;
	
	public void selectPurchaseReceiptNo(String number)
	{
		try {
		waitForElementtobeClickable(driver, purchaseReceiptNo);
		purchaseReceiptNo.click();
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+number+"']")).click();
		}
		catch (Exception e)
		{
			purchaseReceiptNo.click();
			driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+number+"']")).click();
			
		}
		
	}
	
	public void selectProduct(String productname)
	{
		

		try {
			waitForElementtobeClickable(driver, product);
		product.click();
		sleep();
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+productname+"']")).click();
		}
		catch(Exception e)
		{
			waitForElementtobeClickable(driver, product);
			product.click();
			sleep();
			driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+productname+"']")).click();
			
		}
	}
	
	public void enterRFID(String RFID)
	{
		enterRFID.sendKeys(RFID);
		
	}
	
	public void enterSerialNo(String serialNo)
	{
		enterSerialNo.sendKeys(serialNo);
	}
	
	public void enterAisle(String aisle)
	{
		enterAisle.sendKeys(aisle);
	}
	
	public void enterShelf(String shelf)
	{
		enterShelf.sendKeys(shelf);
	}
	public void horizontalScroll()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({inline: 'start', block: 'nearest'});", enterAisle);
        //js.executeScript("window.scrollBy(200, 0);");
	}
	
	public void validateQuantity(String quantity)
	
	{
		String actualQuantity = quantityR.getAttribute("value");

        System.out.println("🔍 Expected Quantity: " + quantity);
        System.out.println("📋 Actual Quantity on Page: " + actualQuantity);

        if  (actualQuantity.trim().equals(quantity.trim()))
        {
            Assert.assertTrue(true, "Quantity validation success");
            Reporter.log("✅ Quantity matches!");
     } 
            else {
            System.out.println("❌ Quantity mismatch! Expected: " + quantity + ", Found: " + actualQuantity);
            Assert.fail("Quantity validation failed!");
            Reporter.log("Quantity validation failed!");
        }
	}
}

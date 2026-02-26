package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import org.testng.Reporter;

public class AssetReceiptForKeeper extends HomePageForManager {

	public AssetReceiptForKeeper(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy (xpath = "//p-dropdown//span[contains(text(),'Purchase')]")
	private WebElement receiptNo;
	
	@FindBy (xpath = "//p-dropdown//span[contains(text(),'UPC')]")
	private WebElement upc;
	
	@FindBy(xpath = "//input[contains(@placeholder,'RFID')]")
	private WebElement enterRFID;
	
	@FindBy(xpath = "//input[contains(@placeholder,'Serial No')]")
	private WebElement enterSerialNo;
	
	@FindBy(xpath = "//input[@placeholder='Quantity Received']")
	private WebElement quantityR;
	
	public void selectReceiptNo (String INnumber)
	{
		receiptNo.click();
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+INnumber+"']")).click();

	}
	 public void selectUPC(String UPC)
	 {
		 
		 try {
			 waitForVisibalityOfElement(driver, upc);
		 upc.click();
		 sleep();
	     driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+UPC+"']")).click();
		 }
		 catch (Exception e)
		 {
			 waitForVisibalityOfElement(driver, upc);
			 upc.click();
			 sleep();
			 driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+UPC+"']")).click();
			 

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

		public void validateQuantity(String quantity)
		
		{
			String actualQuantity = quantityR.getAttribute("value");

	        System.out.println("🔍 Expected Quantity: " + quantity);
	        System.out.println("📋 Actual Quantity on Page: " + actualQuantity);

	        if (actualQuantity.equals(quantity)) {
	            System.out.println("✅ Quantity matches!");
	            Reporter.log("✅ Quantity matches!");
	        } else {
	            System.out.println("❌ Quantity mismatch! Expected: " + quantity + ", Found: " + actualQuantity);
	            Assert.fail("Quantity validation failed!");
	            Reporter.log("Quantity validation failed!");
	        }
		}
}

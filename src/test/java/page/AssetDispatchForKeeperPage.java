package page;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import org.testng.Reporter;

public class AssetDispatchForKeeperPage extends HomePageForStoreKeeperPage {

	public AssetDispatchForKeeperPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy (xpath = "//p-dropdown/..//div/..//span[contains(text(),'Type of Dispatch')]")
	private WebElement typeOfDispatch;
	
	@FindBy (id = "47956")
	private WebElement transfer;
	
	@FindBy (id = "47929")
	private WebElement issuance;
	
	@FindBy (xpath = "//p-dropdown/..//div/..//span[contains(text(),'Product')]")
	private WebElement chooseProduct;
	
	@FindBy(xpath = "//input[contains(@placeholder,'RFID')]")
	private WebElement enterRFID;
	
	@FindBy(xpath = "//input[contains(@placeholder,'Serial No')]")
	private WebElement enterSerialNo;
	
	@FindBy (xpath = "//input[contains(@placeholder,'UPC')]")
	private WebElement getupc;
	
	@FindBy(xpath = "//input[@placeholder='Quantity to Dispatch']")
	private WebElement quantityD;
	
	public void dispatchType(String type)
	{
		typeOfDispatch.click();
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+type+"']")).click();

	}
	
	public void transferNumber(String receiptno)
	{
		try
		{
		     transfer.click();
		//waitForVisibalityOfElement(driver, receiptNo);
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+receiptno+"']")).click();
		}
		catch(Exception e)
		{
			transfer.click();
			//waitForVisibalityOfElement(driver, receiptNo);
			driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+receiptno+"']")).click();
		}
	}
	
	public void issuanceNumber(String receiptno)
	{
		try
		{
		     issuance.click();
		//waitForVisibalityOfElement(driver, receiptNo);
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+receiptno+"']")).click();
		}
		catch(Exception e)
		{
			issuance.click();
			//waitForVisibalityOfElement(driver, receiptNo);
			driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+receiptno+"']")).click();
		}
		
		
	}
	
	public void product(String product)
	{
		chooseProduct.click();
		waitForElementtobeClickable(driver, chooseProduct);
		driver.findElement(By.xpath("//div[contains(@class,'p-dropdown-items-wrapper')]/..//li[@aria-label='"+product+"']")).click();

	}
	
	public void enterRFID(String RFID)
	{
		enterRFID.sendKeys(RFID);
		
	}
	
	public void enterSerialNo(String serialNo)
	{
		try {
		enterSerialNo.sendKeys(serialNo);
		}
		catch(Exception e ){
			enterSerialNo.sendKeys(serialNo);	
		}
	}
	
	public String getUPC()
	{
		return getupc.getText();
	}
	
public void validateQuantity(String quantity)
	
	{
		String actualQuantity = quantityD.getAttribute("value");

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
